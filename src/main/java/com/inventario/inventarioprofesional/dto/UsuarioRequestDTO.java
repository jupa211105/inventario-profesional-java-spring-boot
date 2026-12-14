package com.inventario.inventarioprofesional.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


public class UsuarioRequestDTO {


    @NotBlank(message = "El nombre no debe estar vacio")
    private String nombre;

    @NotNull(message = "El correo no debe estar vacio")
    @Email(message = "El correo debe tener un formato adecuado")
    private String correo;

    @NotBlank(message = "La contraseña no debe estar vacia")
    private String password;


    public UsuarioRequestDTO() {

    }

    public UsuarioRequestDTO(String nombre, String correo, String password) {
        this.nombre = nombre;
        this.correo = correo;
        this.password = password;
    }

    public UsuarioRequestDTO(String correo, String password){
        this.correo = correo;
        this.password = password;
    }


    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public String getPassword() {
        return password;
    }



    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setPassword(String password) {
        this.password = password;
    }


}
