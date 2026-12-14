package com.inventario.inventarioprofesional.exception;

public class ErrorOperacionException extends RuntimeException {
    public ErrorOperacionException (String mensaje, Throwable causa){
        super(mensaje);
    }
}
