package com.edward.ForoHub.domain.Usuario;

import com.fasterxml.jackson.annotation.JsonAlias;
import jakarta.validation.constraints.NotNull;

public record UsuarioDTO(
        @NotNull String nombre,
        @NotNull @JsonAlias("correo_electronico") String correoElectronico
) {
}
