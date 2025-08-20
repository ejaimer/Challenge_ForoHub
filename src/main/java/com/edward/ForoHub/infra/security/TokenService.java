package com.edward.ForoHub.infra.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.edward.ForoHub.domain.Usuario.Usuario;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Service
public class TokenService {

    @Value("${api.security.token.secret}")
    private String secret;

    public String generarToken(Usuario usuario){
        try {
            Algorithm algorithm = Algorithm.HMAC256(secret); //RSA256 es uno de los algoritmos de generacion de token
            String token = JWT.create()
                    .withIssuer("ForoHub edward.com") //dice cual el servidor que esta firmsndo ese token
                    .withSubject(usuario.getCorreoElectronico()) //quien es la persona que se logio
                    .withExpiresAt(fechaExpiracion()) //fecha de expiracion
                    .sign(algorithm); //pasa el algortmo para obtener el token
            return  token;

        } catch (JWTCreationException exception){
            // Invalid Signing configuration / Couldn't convert Claims.
            throw new RuntimeException("Error al generar el token JWT",exception);
        }
    }

    private Instant fechaExpiracion() {
        return LocalDateTime.now().plusHours(5).toInstant(ZoneOffset.of("-05:00"));//la fecha de expiracion son 2 horas despues de que se recibe el login
    }

    public String getSubject(String tokenJWT){
        try {
            //Algorithm algorithm = Algorithm.RSA256(rsaPublicKey, rsaPrivateKey);
            Algorithm algorithm = Algorithm.HMAC256(secret); //RSA256 es uno de los algoritmos de generacion de token
            String verifier = JWT.require(algorithm)
                    // specify any specific claim validations
                    .withIssuer("ForoHub edward.com")
                    // reusable verifier instance
                    .build()
                    .verify(tokenJWT)
                    .getSubject();
            return verifier;

        } catch (JWTVerificationException exception){
            // Invalid signature/claims
            throw new RuntimeException("TokenJWT invalido o expirado",exception);
        }
    }

}
