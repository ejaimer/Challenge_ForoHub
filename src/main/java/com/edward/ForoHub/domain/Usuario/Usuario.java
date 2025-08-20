package com.edward.ForoHub.domain.Usuario;

import com.edward.ForoHub.domain.perfil.Perfil;
import com.edward.ForoHub.domain.respuesta.Respuesta;
import com.edward.ForoHub.domain.topico.Topico;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

//anotaciones de lombok
@Getter             //generar de forma automatica todos los getters
@NoArgsConstructor  //crear un constructor que no tiene ningun atributo , un medioc que no tiene ningun argumento
@AllArgsConstructor //crear un constructor que tiene todos los atributos de medico
@EqualsAndHashCode(of = "id") // el sisitema identifique 2 objetos son iguales si tienen el mismo ID
@Entity(name = "Usuario")
@Table(name = "usuarios")
@ToString(exclude={"perfiles","topicos"})
public class Usuario implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;

    @Column(name="correo_electronico",unique = true,nullable = false)
    private String correoElectronico;

    private String contrasena;

    // Relación con tópicos (un usuario puede ser autor de varios tópicos)
    @OneToMany(mappedBy = "autor" , cascade = CascadeType.ALL,fetch = FetchType.LAZY,orphanRemoval = true)
    private List<Topico> topicos =new ArrayList<>();

    // Relación con respuestas (un usuario puede ser autor de varias respuestas)
    @OneToMany(mappedBy = "autor", cascade = CascadeType.ALL,fetch = FetchType.LAZY, orphanRemoval = true)
    private List<Respuesta> respuestas = new ArrayList<>();

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name="usuarios_perfiles",//nombre de la tabla intermedia
            joinColumns = @JoinColumn(name="usuario_id"),//FK_ hacia usuario
            inverseJoinColumns = @JoinColumn(name="perfil_id")// FK hacia perfil
    )
    private List<Perfil> perfiles=new ArrayList<>();


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_USER"));//roles que existen dentro de nuestra aplicacion(administrador , moderador)
    }

    @Override
    public String getPassword() {
        return contrasena;
    }

    @Override
    public String getUsername() {
        return correoElectronico;
    }

    @Override
    public boolean isAccountNonExpired() {
        //return UserDetails.super.isAccountNonExpired();
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        //return UserDetails.super.isAccountNonLocked();
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        //return UserDetails.super.isCredentialsNonExpired();
        return true;
    }

    @Override
    public boolean isEnabled() {
        //return UserDetails.super.isEnabled();
        return true;
    }

}
