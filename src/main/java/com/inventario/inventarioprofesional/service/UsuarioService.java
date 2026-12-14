package com.inventario.inventarioprofesional.service;

import com.inventario.inventarioprofesional.exception.*;
import com.inventario.inventarioprofesional.model.Usuario;
import com.inventario.inventarioprofesional.repository.UsuarioRepository;
import com.inventario.inventarioprofesional.security.JwtService;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.cert.CertificateRevokedException;
import java.util.Optional;

@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder, JwtService jwtService){ this.usuarioRepository = usuarioRepository; this.passwordEncoder = passwordEncoder; this.jwtService = jwtService; }

    public void registrarUsuario(Usuario usuario){
        try{
            if(usuarioRepository.existsByCorreo(usuario.getCorreo())){
                throw new CorreoDuplicadoException("El correo ingresado. Ya esta registrado en otro usuario.");
            }
            usuario.setActivo(true);
            usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
            usuarioRepository.saveAndFlush(usuario);
        }
        catch (DataIntegrityViolationException e){
            throw new ErrorOperacionException("Error al registar el usuario en la base de datos", e);
        }
    }

    public Usuario listarUsuario(String correo){
            return usuarioRepository.findByCorreo(correo)
                    .orElseThrow(() ->
                            new RecursoNoEncontradoException("Correo inexistente al momento de buscar usuario"));
    }

    public String autenticarUsuario(String correo, String password){
        Usuario usuario = usuarioRepository.findByCorreo(correo)
                .orElseThrow(() ->
                        new RecursoNoEncontradoException("Correo inexistente al momento de iniciar session"));

        if(!usuario.getActivo()){
            throw new UsuarioDesactivadoException("Usuario desactivado al momento de iniciar sesion");
        }

        if(!passwordEncoder.matches(password, usuario.getPassword())){
            throw new CredencialesInvalidasException("Contraseña incorrecta al momento de iniciar session");
        }

        return jwtService.generarToken(usuario.getCorreo(), usuario.getId());
    }
}
