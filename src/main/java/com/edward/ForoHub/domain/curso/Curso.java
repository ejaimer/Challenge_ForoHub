package com.edward.ForoHub.domain.curso;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

//anotaciones de lombok
@Getter             //generar de forma automatica todos los getters
@NoArgsConstructor  //crear un constructor que no tiene ningun atributo , un medioc que no tiene ningun argumento
@AllArgsConstructor //crear un constructor que tiene todos los atributos de medico
@EqualsAndHashCode(of = "id") // el sisitema identifique 2 objetos son iguales si tienen el mismo ID
@Entity(name = "Curso")
@Table(name = "cursos")
public class Curso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String categoria;
}
