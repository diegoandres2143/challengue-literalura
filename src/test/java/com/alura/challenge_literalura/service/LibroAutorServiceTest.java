package com.alura.challenge_literalura.service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.alura.challenge_literalura.model.Autor;
import com.alura.challenge_literalura.model.DatosAutor;
import com.alura.challenge_literalura.model.DatosLibro;
import com.alura.challenge_literalura.model.Libro;
import com.alura.challenge_literalura.repository.AutorRepository;
import com.alura.challenge_literalura.repository.LibroRepository;

class LibroAutorServiceTest {
    private LibroRepository libroRepository;
    private AutorRepository autorRepository;
    private LibroAutorService service;

    @BeforeEach
    @SuppressWarnings("unused")
    void setUp() {
        libroRepository = mock(LibroRepository.class);
        autorRepository = mock(AutorRepository.class);
        service = new LibroAutorService(libroRepository, autorRepository);
    }

    @Test
    void registrarLibroConDatosValidos() {
        DatosLibro datos = mock(DatosLibro.class);
        when(datos.titulo()).thenReturn("Test Libro");
        when(datos.idiomas()).thenReturn(List.of("es"));
        when(datos.numeroDescargas()).thenReturn(100);
        when(datos.autores()).thenReturn(List.of(mock(DatosAutor.class)));
        when(libroRepository.save(any(Libro.class))).thenAnswer(i -> i.getArguments()[0]);
        Optional<Libro> resultado = service.registrarLibro(datos);
        assertTrue(resultado.isPresent());
        assertEquals("Test Libro", resultado.get().getTitulo());
    }

    @Test
    void registrarLibroConDatosNulos() {
        Optional<Libro> resultado = service.registrarLibro(null);
        assertTrue(resultado.isEmpty());
    }

    @Test
    void listarLibrosVacio() {
        when(libroRepository.findAll()).thenReturn(Collections.emptyList());
        List<Libro> libros = service.listarLibros();
        assertTrue(libros.isEmpty());
    }

    @Test
    void listarAutoresVacio() {
        when(autorRepository.findAll()).thenReturn(Collections.emptyList());
        List<Autor> autores = service.listarAutores();
        assertTrue(autores.isEmpty());
    }
}
