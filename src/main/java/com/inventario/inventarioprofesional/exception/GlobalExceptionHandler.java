package com.inventario.inventarioprofesional.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, Object>> manejarErrorJson(HttpMessageNotReadableException exception){

        Map<String, Object> respuesta = new LinkedHashMap<>();


        respuesta.put("success", false);
        respuesta.put("message", "Error en los datos enviados");
        respuesta.put("error", "El formato o tipo de dato del JSON no es valido");

        return ResponseEntity.badRequest().body(respuesta);
    }

    @ExceptionHandler(ErrorOperacionException.class)
    public ResponseEntity<Map<String, Object>> manejarErrorIntegridad(ErrorOperacionException e){
        Map<String, Object> respuesta = new LinkedHashMap<>();

        respuesta.put("success", false);
        respuesta.put("message", e.getMessage());

        return ResponseEntity.internalServerError().body(respuesta);
    }

    @ExceptionHandler(RecursoNoEncontradoException.class)
    public ResponseEntity<Map<String, Object>> manejarRecursoNoEncontrado(RecursoNoEncontradoException e){

        Map<String, Object> respuesta = new LinkedHashMap<>();

        respuesta.put("success", false);
        respuesta.put("message", e.getMessage());

        return ResponseEntity.status(404).body(respuesta);

    }

    @ExceptionHandler(CorreoDuplicadoException.class)
    public ResponseEntity<Map<String, Object>> manejarCorreoDuplicado(CorreoDuplicadoException e){

        Map<String,Object> respuesta = new LinkedHashMap<>();

        respuesta.put("success", false);
        respuesta.put("message", e.getMessage());

        return ResponseEntity.status(409).body(respuesta);
    }

    @ExceptionHandler(ProveedorProductoDesactivado.class)
    public ResponseEntity<Map<String, Object>> manejarProveedorDesactivado(ProveedorProductoDesactivado e){

        Map<String, Object> respuesta = new LinkedHashMap<>();

        respuesta.put("success", false);
        respuesta.put("message", e.getMessage());

        return ResponseEntity.status(422).body(respuesta);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> manejarErroresValidacion(MethodArgumentNotValidException e){
        Map<String, Object> respuesta = new LinkedHashMap<>();
        Map<String, Object> errores = new LinkedHashMap<>();

        e.getBindingResult().getFieldErrors().forEach(error ->
                errores.put(error.getField(), error.getDefaultMessage()));

        respuesta.put("success", false);
        respuesta.put("message", "Error en la validacion");
        respuesta.put("errors", errores);

        return ResponseEntity.status(400).body(respuesta);
    }

    @ExceptionHandler(CredencialesInvalidasException.class)
    public ResponseEntity<Map<String, Object>> credencialesInvalidas(CredencialesInvalidasException e){
        Map<String, Object> respuesta = new LinkedHashMap<>();
        Map<String, Object> errores = new LinkedHashMap<>();


        respuesta.put("success", false);
        respuesta.put("message", e.getMessage());

        return ResponseEntity.status(401).body(respuesta);

    }

    @ExceptionHandler(UsuarioDesactivadoException.class)
    public ResponseEntity<Map<String, Object>> usuarioDesactivado(UsuarioDesactivadoException e){
        Map<String, Object> respuesta = new LinkedHashMap<>();


        respuesta.put("success", false);
        respuesta.put("message", e.getMessage());

        return ResponseEntity.status(401).body(respuesta);

    }

    @ExceptionHandler(TokenExpiradoException.class)
    public ResponseEntity<Map<String, Object>> tokenExpirado(TokenExpiradoException e){
        Map<String, Object> respuesta = new LinkedHashMap<>();

        respuesta.put("success", false);
        respuesta.put("message", e.getMessage());

        return ResponseEntity.status(401).body(respuesta);
    }

    @ExceptionHandler(TokenInvalidoException.class)
    public ResponseEntity<Map<String, Object>> tokenInvalido(TokenInvalidoException e){
        Map<String, Object> respuesta = new LinkedHashMap<>();

        respuesta.put("success", false);
        respuesta.put("message", e.getMessage());

        return ResponseEntity.status(401).body(respuesta);
    }

    @ExceptionHandler(TokenNuloException.class)
    public ResponseEntity<Map<String, Object>> tokenNulo(TokenNuloException e){
        Map<String, Object> respuesta = new LinkedHashMap<>();

        respuesta.put("success", false);
        respuesta.put("message", e.getMessage());

        return ResponseEntity.status(401).body(respuesta);
    }

    @ExceptionHandler(TokenFirmaException.class)
    public ResponseEntity<Map<String, Object>> tokenFirma(TokenFirmaException e){
        Map<String, Object> respuesta = new LinkedHashMap<>();

        respuesta.put("success", false);
        respuesta.put("message", e.getMessage());

        return ResponseEntity.status(401).body(respuesta);
    }

    @ExceptionHandler(TokenRevocadoException.class)
    public ResponseEntity<Map<String, Object>> tokenRevocado(TokenRevocadoException e){
        Map<String, Object> respuesta = new LinkedHashMap<>();

        respuesta.put("success", false);
        respuesta.put("message", e.getMessage());

        return ResponseEntity.status(401).body(respuesta);
    }


}
