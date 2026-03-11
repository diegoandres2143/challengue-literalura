
package com.alura.challenge_literalura.service;

import java.util.List;
import java.util.Optional;

import com.alura.challenge_literalura.dto.AutorDTO;
import com.alura.challenge_literalura.dto.LibroDTO;
import com.alura.challenge_literalura.model.Autor;
import com.alura.challenge_literalura.model.DatosLibro;
import com.alura.challenge_literalura.model.Libro;
import com.alura.challenge_literalura.repository.AutorRepository;
import com.alura.challenge_literalura.repository.LibroRepository;

public class LibroAutorService {

        public LibroDTO toLibroDTO(Libro libro) {
            if (libro == null) return null;
            return new LibroDTO(
                    libro.getTitulo(),
                    libro.getIdioma(),
                    libro.getNumeroDescargas(),
                    libro.getAutor() != null ? libro.getAutor().getNombre() : "Desconocido"
            );
        }

        public AutorDTO toAutorDTO(Autor autor) {
            if (autor == null) return null;
            List<String> titulos = autor.getLibros() != null ? autor.getLibros().stream().map(Libro::getTitulo).toList() : List.of();
            return new AutorDTO(
                    autor.getNombre(),
                    autor.getAnioNacimiento(),
                    autor.getAnioFallecimiento(),
                    titulos
            );
        }
    private final LibroRepository libroRepository;
    private final AutorRepository autorRepository;

    public LibroAutorService(LibroRepository libroRepository, AutorRepository autorRepository) {
        this.libroRepository = libroRepository;
        this.autorRepository = autorRepository;
    }

    public Optional<Libro> registrarLibro(DatosLibro datos) {
        if (datos == null) return Optional.empty();
        Libro libro = new Libro(datos);
        String nombreAutor = (datos.autores() != null && !datos.autores().isEmpty()) ? datos.autores().get(0).nombre() : null;
        Autor autor = (nombreAutor != null) ? autorRepository.findByNombre(nombreAutor) : null;
        if (autor != null) {
            libro.addAutor(autor);
            libro.setAutor(autor);
        } else if (libro.getAutor() != null) {
            autorRepository.save(libro.getAutor());
        }
        try {
            libroRepository.save(libro);
            return Optional.of(libro);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    public List<Libro> listarLibros() {
        return libroRepository.findAll();
    }

    public List<Autor> listarAutores() {
        return autorRepository.findAll();
    }

    public List<Autor> autoresVivosAnio(int anio) {
        return autorRepository.buscarAutoresVivosPorAnio(anio);
    }

    public List<Libro> librosPorIdioma(String idioma) {
        return libroRepository.findByIdiomaIgnoreCase(idioma);
    }
}
