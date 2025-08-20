package com.edward.ForoHub.domain.perfil;

import com.edward.ForoHub.domain.Usuario.Usuario;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter             //generar de forma automatica todos los getters
@NoArgsConstructor  //crear un constructor que no tiene ningun atributo , un medioc que no tiene ningun argumento
@AllArgsConstructor //crear un constructor que tiene todos los atributos de medico
@EqualsAndHashCode(of = "id") // el sisitema identifique 2 objetos son iguales si tienen el mismo ID
@Entity(name = "Perfil")
@Table(name = "perfiles")
@ToString(exclude = "usuarios")
public class Perfil {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;

    @ManyToMany(mappedBy = "perfiles")
    private List<Usuario> usuarios; // este lado no maneja la tabla intermedia , se guarda desde el lado propietario(Usuario)

}
