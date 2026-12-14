package com.inventario.inventarioprofesional.security;


import com.inventario.inventarioprofesional.exception.TokenExpiradoException;
import com.inventario.inventarioprofesional.exception.TokenFirmaException;
import com.inventario.inventarioprofesional.exception.TokenInvalidoException;
import com.inventario.inventarioprofesional.exception.TokenNuloException;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.SignatureException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.UUID;

@Service
public class JwtService {
    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private long expiration;

    private SecretKey obtenerClave(){
        return Keys.hmacShaKeyFor(
                secret.getBytes(StandardCharsets.UTF_8)
        );
    }

    public String generarToken(String correo, Long id){
        Date fechaActual = new Date();

        Date fechaExpiracion = new Date(
                fechaActual.getTime() + expiration
        );

        return Jwts.builder()
                .id(UUID.randomUUID().toString())
                .subject(correo)
                .claim("id", id)
                .issuedAt(fechaActual)
                .expiration(fechaExpiracion)
                .signWith(obtenerClave())
                .compact();
    }

    public Claims validarToken(String token){
        try{
            return Jwts.parser()
                    .verifyWith(obtenerClave())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();

        }
        catch (ExpiredJwtException e){
            throw  new TokenExpiradoException("El token ha expirado");
        }
        catch (SignatureException e){
            throw new TokenFirmaException("La firma del token no coincide");
        }
        catch (MalformedJwtException | UnsupportedJwtException e){
            throw new TokenInvalidoException("El token no es valido");
        }
        catch (IllegalArgumentException e){
            throw new TokenNuloException("El token es nulo o esta vacio");
        }
        catch (JwtException e){
            throw new TokenInvalidoException("No se pudo validar el token");
        }

    }

    public String obtenerJti(String token){
        Claims claims = validarToken(token);
        return claims.getId();
    }

}
