package com.inventario.inventarioprofesional.model;

import jakarta.persistence.*;

@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @Column(name = "correo", nullable = false, unique = true)
    private String correo;

    @Column(name = "password", nullable = false)
    private String password;

    @Column(name = "activo", nullable = false)
    private Boolean activo;

    public Usuario(){

    }

    public Usuario(String nombre, String correo, String password){
        this.nombre = nombre;
        this.correo = correo;
        this.password = password;
    }


    public Usuario(Long id, String nombre, String correo, String password, Boolean activo){
        this.id= id;
        this.nombre = nombre;
        this.correo = correo;
        this.password = password;
        this.activo = activo;
    }

    public Long getId(){
        return id;
    }
    public String getNombre(){ return nombre; }
    public String getCorreo(){ return  correo; }
    public String getPassword(){ return password; }
    public Boolean getActivo(){ return activo; }

    public void setId(Long id) { this.id= id; }
    public void setNombre(String nombre) { this.nombre=nombre; }
    public void setCorreo(String correo) { this.correo=correo; }
    public void setPassword(String password) { this.password=password; }
    public void setActivo(Boolean activo) { this.activo=activo; }
}
