package com.inventario.inventarioprofesional.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ProveedorRequestDTO {
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "El nit es obligatorio")
    private  String nit;

    @NotBlank(message = "El telefono es obligatorio")
    private  String telefono;

    @Email(message = "El correo no tiene un  formato valido")
    @NotBlank(message = "El correo es obligatorio")
    private String correo;

    @NotBlank(message = "La direccion es obligatorio")
    private String direccion;

    @NotNull(message = "El estado es obligatorio")
    private Boolean activo;


    public ProveedorRequestDTO(){

    }

    public ProveedorRequestDTO(String nombre, String nit, String telefono, String correo, String direccion, Boolean activo){
        this.nombre = nombre;
        this.nit = nit;
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
        this.activo = activo;
    }




    public String getNombre() { return  nombre; }
    public String getNit(){ return  nit; }
    public String getTelefono(){ return  telefono; }
    public String getCorreo(){ return  correo; }
    public String getDireccion(){ return  direccion; }
    public Boolean getActivo(){ return activo;}

    public void setNombre (String nombre){ this.nombre = nombre;}
    public void setNit (String nit ){ this.nit = nit; }
    public void setTelefono (String telefono){ this.telefono = telefono; }
    public void setCorreo (String correo){ this.correo = correo; }
    public void setDireccion (String direccion){ this.direccion = direccion; }
    public void setActivo(Boolean activo){ this.activo = activo; }
}
