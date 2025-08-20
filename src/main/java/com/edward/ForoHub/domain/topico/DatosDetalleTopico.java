package com.edward.ForoHub.domain.topico;

import com.edward.ForoHub.domain.Usuario.Usuario;
import com.edward.ForoHub.domain.curso.Curso;
import com.edward.ForoHub.domain.respuesta.Respuesta;

import java.time.LocalDateTime;
import java.util.List;

public record DatosDetalleTopico(
        Long id,
        String titulo,
        String mensaje,
        LocalDateTime fechaCreacion,
        String Status,
        List<Respuesta> respuestas
) {
    public DatosDetalleTopico(Topico topico){
        this(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getFechaCreacion(),
                topico.getStatus(),
                topico.getRespuestas()
        );
    }
}
