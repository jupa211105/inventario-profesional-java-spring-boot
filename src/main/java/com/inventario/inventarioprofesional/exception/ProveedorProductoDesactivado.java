package com.inventario.inventarioprofesional.exception;

public class ProveedorProductoDesactivado extends RuntimeException{
    public ProveedorProductoDesactivado(String mensaje){
        super(mensaje);
    }
}
