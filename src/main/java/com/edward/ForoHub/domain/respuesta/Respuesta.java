package com.edward.ForoHub.domain.respuesta;

import com.edward.ForoHub.domain.Usuario.Usuario;
import com.edward.ForoHub.domain.topico.Topico;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

//anotaciones de lombok
@Getter             //generar de forma automatica todos los getters
@NoArgsConstructor  //crear un constructor que no tiene ningun atributo , un medioc que no tiene ningun argumento
@AllArgsConstructor //crear un constructor que tiene todos los atributos de medico
@EqualsAndHashCode(of = "id") // el sisitema identifique 2 objetos son iguales si tienen el mismo ID
@Entity(name = "Respuesta")
@Table(name = "respuestas")
public class Respuesta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String mensaje;

    @ManyToOne
    @JoinColumn(name = "topico_id",nullable = false)
    @JsonBackReference
    private Topico topico;

    private LocalDateTime fechaCreacion;

    @ManyToOne
    @JoinColumn(name = "autor_id",nullable = false)
    private Usuario autor;

    private boolean Solucion;
}
