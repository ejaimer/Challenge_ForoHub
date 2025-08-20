package com.edward.ForoHub.domain.topico;

import com.edward.ForoHub.domain.Usuario.Usuario;
import com.edward.ForoHub.domain.curso.Curso;
import com.edward.ForoHub.domain.respuesta.Respuesta;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

//anotaciones de lombok
@Getter             //generar de forma automatica todos los getters
@NoArgsConstructor  //crear un constructor que no tiene ningun atributo , un medioc que no tiene ningun argumento
@AllArgsConstructor //crear un constructor que tiene todos los atributos de topico
@EqualsAndHashCode(of = "id") // el sisitema identifique 2 objetos son iguales si tienen el mismo ID
@Entity(name = "Topico")
@Table(name = "topicos")
public class Topico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String mensaje;
    private LocalDateTime fechaCreacion;
    private String status;

    @ManyToOne // muchos topicos pertenecen al mismo autos
    @JoinColumn(name = "autor_id",nullable = false) // define la columna en la tabla topicos(columna autor_id) que guarda relacion con la tabla autores.
    @JsonBackReference
    private Usuario autor; //nullable=false , no puede existir u topico sin autor

    @ManyToOne
    @JoinColumn(name = "curso_id",nullable = false)
    private Curso curso;

    @OneToMany(mappedBy = "topico",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    @JsonManagedReference
    private List<Respuesta> respuestas;

    public Topico(DatosRegistroTopico datosRegistroTopico){
        this.id = null;
        this.titulo = datosRegistroTopico.titulo();
        this.mensaje = datosRegistroTopico.mensaje();
        this.fechaCreacion = datosRegistroTopico.fechaCreacion();
        this.status = datosRegistroTopico.status();
        this.autor = datosRegistroTopico.autor();
        this.curso = datosRegistroTopico.curso();
        this.respuestas = datosRegistroTopico.respuestas();

    }

}

