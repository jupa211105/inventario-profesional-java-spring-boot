package com.inventario.inventarioprofesional.security;

import com.inventario.inventarioprofesional.exception.TokenExpiradoException;
import com.inventario.inventarioprofesional.exception.TokenFirmaException;
import com.inventario.inventarioprofesional.exception.TokenInvalidoException;
import com.inventario.inventarioprofesional.exception.TokenNuloException;
import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private final JwtService jwtService;

    public JwtAuthenticationFilter(JwtService jwtService){ this.jwtService = jwtService; }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException{

        String authorization = request.getHeader("Authorization");

        if(authorization != null && authorization.startsWith("Bearer ")){

            String token = authorization.substring(7);

            try{
                Claims claims = jwtService.validarToken(token);

                String correo = claims.getSubject();
                Long id = claims.get("id", Long.class);

                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(
                                correo,
                                null,
                                AuthorityUtils.NO_AUTHORITIES
                        );

                SecurityContextHolder.getContext().setAuthentication(authentication);

            }
            catch (TokenExpiradoException | TokenInvalidoException | TokenNuloException | TokenFirmaException e){
                SecurityContextHolder.clearContext();

                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");

                response.getWriter().write(
                        "{\"success\":false,\"message\":\"" + e.getMessage() + "\"}"
                );

                return;
            }

        }

        filterChain.doFilter(request, response);

    }
}
