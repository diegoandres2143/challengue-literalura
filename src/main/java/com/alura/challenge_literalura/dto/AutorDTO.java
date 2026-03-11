package com.alura.challenge_literalura.dto;

import java.util.List;

public record AutorDTO(String nombre, int anioNacimiento, int anioFallecimiento, List<String> libros) {}
