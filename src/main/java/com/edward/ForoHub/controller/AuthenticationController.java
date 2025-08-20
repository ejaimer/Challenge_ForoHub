package com.edward.ForoHub.controller;

import com.edward.ForoHub.domain.Usuario.DatosAutenticacion;
import com.edward.ForoHub.domain.Usuario.Usuario;
import com.edward.ForoHub.infra.security.DatosTokenJWT;
import com.edward.ForoHub.infra.security.TokenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class AuthenticationController {
    @Autowired
    private TokenService tokenService;

    @Autowired
    private AuthenticationManager authenticationManager;


    @PostMapping
    public ResponseEntity iniciarSesion(@RequestBody @Valid DatosAutenticacion datosAutenticacion){
        // construye el token de autenticación (username + password)
        var authenticationToken = new UsernamePasswordAuthenticationToken(datosAutenticacion.correElectronico(),datosAutenticacion.contrasena());
        // autentica con AuthenticationManager
        var autenticacion = authenticationManager.authenticate(authenticationToken); //token es el login mas contraseña en formato especifico , este token es de tipo USernamePaswword

        // genera tokenJWT usando el usuario autenticado
        var tokenJWT = tokenService.generarToken((Usuario) autenticacion.getPrincipal());

        return  ResponseEntity.ok(new DatosTokenJWT(tokenJWT));

    }
}
