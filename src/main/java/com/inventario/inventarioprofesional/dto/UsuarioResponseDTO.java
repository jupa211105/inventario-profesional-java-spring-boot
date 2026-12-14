package com.inventario.inventarioprofesional.dto;

import com.inventario.inventarioprofesional.model.Usuario;

public class UsuarioResponseDTO {
    private Long id;
    private String nombre;
    private String correo;
    private Boolean activo;


    public UsuarioResponseDTO(){}


    public UsuarioResponseDTO(Long id, String nombre, String correo, Boolean activo){
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.activo = activo;
    }


    public Long getId(){
        return id;
    }
    public String getNombre(){ return nombre; }
    public String getCorreo(){ return  correo; }
    public Boolean getActivo(){ return activo; }

    public void setId(Long id) { this.id= id; }
    public void setNombre(String nombre) { this.nombre=nombre; }
    public void setCorreo(String correo) { this.correo=correo; }
    public void setActivo(Boolean activo) { this.activo=activo; }


    public static UsuarioResponseDTO desdeUsuario(Usuario usuario){
        return new UsuarioResponseDTO(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getCorreo(),
                usuario.getActivo()
        );
    }
}
