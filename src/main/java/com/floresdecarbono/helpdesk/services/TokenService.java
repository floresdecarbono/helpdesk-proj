package com.floresdecarbono.helpdesk.services;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.floresdecarbono.helpdesk.models.Usuario;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Service
public class TokenService {

    @Value("${api.security.token.secret}")
    private String secret;

    public String generateToken(Usuario usuario) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(secret);
            String token = JWT.create()
                    .withIssuer("helpdesk-api") // Issuer -> emissor do token
                    .withSubject(usuario.getEmail()) // Subject -> usuário que recebe o token
                    .withExpiresAt(generatedExpirationDate()) // tempo em que o token irá expirar
                    .sign(algorithm); // faz a assinatura e geração final do token

            return token;
        } catch (JWTCreationException err) {
            throw new RuntimeException("Erro durante geração do token:  ", err);
        }
    }

    public String validateToken(String token) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(secret);
            return JWT.require(algorithm)
                    .withIssuer("helpdesk-api")
                    .build()
                    .verify(token)
                    .getSubject();
        } catch (JWTVerificationException err) {
            return ""; // o método que receber uma string vazia perceberá que não há usuário autorizado e retornará unauthorized
        }
    }

    private Instant generatedExpirationDate() {
        return LocalDateTime.now()
                .plusHours(2).
                toInstant(ZoneOffset.of("-03:00"));
                // timezone de brasília (-03:00)
    }
}
