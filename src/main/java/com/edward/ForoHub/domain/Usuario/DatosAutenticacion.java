package com.edward.ForoHub.domain.Usuario;

import com.fasterxml.jackson.annotation.JsonAlias;

public record DatosAutenticacion(

        @JsonAlias("correo_electronico") String correElectronico,
        String contrasena
) {
}
