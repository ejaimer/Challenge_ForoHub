package com.edward.ForoHub.domain.curso;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CursoDTO(
        @NotBlank String nombre,
        @NotBlank String categoria
) {
}
