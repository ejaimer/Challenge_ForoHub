package com.edward.ForoHub.domain.topico;

import com.edward.ForoHub.domain.Usuario.Usuario;
import com.edward.ForoHub.domain.Usuario.UsuarioDTO;
import com.edward.ForoHub.domain.curso.Curso;
import com.edward.ForoHub.domain.curso.CursoDTO;
import com.edward.ForoHub.domain.respuesta.Respuesta;
import com.fasterxml.jackson.annotation.JsonAlias;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.apache.logging.log4j.message.StringFormattedMessage;

import java.time.LocalDateTime;
import java.util.List;

public record DatosRegistroTopico(
        @NotBlank String titulo,
        @NotBlank String mensaje,
        @JsonAlias("fecha_de_creacion") @NotNull @FutureOrPresent LocalDateTime fechaCreacion,
        @NotNull Long idAutor,
        @NotNull Long idCurso
) {

}
