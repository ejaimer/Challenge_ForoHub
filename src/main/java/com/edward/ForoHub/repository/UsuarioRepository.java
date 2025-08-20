package com.edward.ForoHub.repository;

import com.edward.ForoHub.domain.Usuario.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

public interface UsuarioRepository extends JpaRepository<Usuario,Long> {
    UserDetails findByCorreoElectronico(String correoElectronico);
}
