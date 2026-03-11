package com.alura.challenge_literalura.principal;

import java.util.List;
import java.util.Scanner;

import com.alura.challenge_literalura.model.Autor;
import com.alura.challenge_literalura.model.DatosLibro;
import com.alura.challenge_literalura.model.DatosResultados;
import com.alura.challenge_literalura.model.Libro;
import com.alura.challenge_literalura.repository.AutorRepository;
import com.alura.challenge_literalura.repository.LibroRepository;
import com.alura.challenge_literalura.service.ConsumoAPI;
import com.alura.challenge_literalura.service.ConvierteDatos;
import com.alura.challenge_literalura.service.LibroAutorService;

public class Principal {
    private final Scanner scanner = new Scanner(System.in);
    private static final String URL_BASE = "https://gutendex.com/books";
    private final ConsumoAPI consumoApi = new ConsumoAPI();
    private final ConvierteDatos conversor = new ConvierteDatos();

    private final LibroAutorService libroAutorService;

    public Principal(LibroRepository libroRepository, AutorRepository autorRepository) {
        this.libroAutorService = new LibroAutorService(libroRepository, autorRepository);
    }
    public void muestraElMenu() {
        int opcion = -1;
        while (opcion != 0) {
            String menu = """
                    =====================================
                    ¡Bienvenido a Literalura!
                    -------------------------------------
                    Selecciona una opción ingresando su número:
                    1 - Buscar libro por título
                    2 - Ver todos los libros registrados
                    3 - Ver todos los autores registrados
                    4 - Autores vivos en un año específico
                    5 - Listar libros por idioma
                    0 - Salir de la aplicación
                    =====================================
                    """;
            System.out.println(menu);
            System.out.print("Tu elección: ");
            String input = scanner.nextLine();
            try {
                opcion = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Error: Debes ingresar un número válido. Intenta nuevamente.");
                continue;
            }

            switch (opcion) {
                case 1 -> buscarLibro();
                case 2 -> listarLibros();
                case 3 -> listarAutores();
                case 4 -> autoresVivosAnioDeterminado();
                case 5 -> listarLibrosPorIdioma();
                case 0 -> System.out.println("¡Gracias por usar Literalura! Hasta la próxima.");
                default -> System.out.println("Opción inválida. Intenta nuevamente.");
            }
        }
    }

    private DatosLibro getDatosLibro() {
        System.out.print("Escribe el título del libro que deseas buscar: ");
        String nombreLibro = scanner.nextLine();
        if (nombreLibro == null || nombreLibro.trim().isEmpty()) {
            throw new IllegalArgumentException("El título no puede estar vacío.");
        }
        String url = URL_BASE + "?search=" + nombreLibro.replace(" ", "+");
        System.out.println("URL solicitada: " + url);
        String json;
        try {
            json = consumoApi.obtenerDatos(url);
        } catch (Exception e) {
            System.out.println("Error al conectar con la API: " + e.getMessage());
            throw new RuntimeException("No se pudo obtener datos del libro.");
        }
        if (json == null || json.trim().isEmpty()) {
            System.out.println("La respuesta de la API está vacía. No se pudo obtener información del libro.");
            throw new RuntimeException("Respuesta vacía de la API");
        }
        System.out.println("Respuesta de la API: " + json); // Para depuración
        DatosResultados datos = conversor.obtenerDatos(json, DatosResultados.class);
        if (datos == null || datos.libros() == null || datos.libros().isEmpty()) {
            throw new IndexOutOfBoundsException("Libro no encontrado");
        }
        return datos.libros().get(0);

    }


    private void buscarLibro() {
        try {
            DatosLibro datos = getDatosLibro();
            if (datos == null) {
                System.out.println("No se pudo obtener información del libro.");
                return;
            }
            var resultado = libroAutorService.registrarLibro(datos);
            if (resultado.isPresent()) {
                System.out.println("¡Libro registrado exitosamente! Detalles:");
                System.out.println(resultado.get());
            } else {
                System.out.println("No se pudo registrar el libro (puede que ya exista o haya un error).");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Libro no encontrado. Intenta con otro título.");
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        }

    }

    private void listarLibros() {
        List<Libro> libros = libroAutorService.listarLibros();
        if (libros == null || libros.isEmpty()) {
            System.out.println("No hay libros registrados aún. ¡Agrega el primero!");
        } else {
            System.out.println("\nLibros registrados:");
            libros.forEach(System.out::println);
        }

    }

    private void listarAutores() {
        List<Autor> autores = libroAutorService.listarAutores();
        if (autores == null || autores.isEmpty()) {
            System.out.println("No hay autores registrados todavía.");
        } else {
            System.out.println("\nAutores registrados:");
            autores.forEach(System.out::println);
        }
    }

    private void autoresVivosAnioDeterminado() {
        System.out.print("Ingresa el año para buscar autores vivos: ");
        String input = scanner.nextLine();
        int anio;
        try {
            anio = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("Error: Debes ingresar un año válido.");
            return;
        }

        List<Autor> autoresVivos;
        try {
            autoresVivos = libroAutorService.autoresVivosAnio(anio);
        } catch (Exception e) {
            System.out.println("Error al buscar autores: " + e.getMessage());
            return;
        }

        if (autoresVivos == null || autoresVivos.isEmpty()) {
            System.out.println("No se encontraron autores vivos en ese año.");
        } else {
            System.out.println("\nAutores vivos en el año " + anio + ":");
            autoresVivos.forEach(System.out::println);
        }

    }

    private void listarLibrosPorIdioma() {
        String opciones = """
                Elige el idioma para buscar libros:
                es - Español
                en - Inglés
                """;
        System.out.print(opciones + "Tu elección: ");
        String opcion = scanner.nextLine();
        if (opcion == null || opcion.trim().isEmpty()) {
            System.out.println("Debes ingresar un idioma.");
            return;
        }
        if (opcion.equalsIgnoreCase("es") || opcion.equalsIgnoreCase("en")) {
            List<Libro> librosIdioma;
            try {
                librosIdioma = libroAutorService.librosPorIdioma(opcion);
            } catch (Exception e) {
                System.out.println("Error al buscar libros por idioma: " + e.getMessage());
                return;
            }
            if (librosIdioma == null || librosIdioma.isEmpty()) {
                System.out.println("No se encontraron libros en el idioma seleccionado.");
            } else {
                System.out.println("\nLibros en idioma '" + opcion + "':");
                librosIdioma.forEach(System.out::println);
            }
        } else {
            System.out.println("Opción de idioma no válida. Intenta con 'es' o 'en'.");
        }

    }


}