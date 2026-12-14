package com.inventario.inventarioprofesional.dto;

import com.inventario.inventarioprofesional.model.Proveedor;

import java.util.List;

public class ProveedorResponseDTO {
    private Long id;
    private String nombre;
    private  String nit;
    private  String telefono;
    private String correo;
    private String direccion;
    private Boolean activo;


    public ProveedorResponseDTO(){

    }


    public ProveedorResponseDTO(Long id, String nombre, String nit, String telefono, String correo, String direccion, Boolean activo){
        this.id = id;
        this.nombre = nombre;
        this.nit = nit;
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
        this.activo = activo;
    }

    public Long getId(){ return id; }
    public String getNombre() { return  nombre; }
    public String getNit(){ return  nit; }
    public String getTelefono(){ return  telefono; }
    public String getCorreo(){ return  correo; }
    public String getDireccion(){ return  direccion; }
    public Boolean getActivo(){ return activo; }


    public void setId(Long id){ this.id = id; }
    public void setNombre (String nombre){ this.nombre = nombre;}
    public void setNit (String nit ){ this.nit = nit; }
    public void setTelefono (String telefono){ this.telefono = telefono; }
    public void setCorreo (String correo){ this.correo = correo; }
    public void setDireccion (String direccion){ this.direccion = direccion; }
    public void setActivo(Boolean activo){ this.activo = activo;}

    public static ProveedorResponseDTO desdeProveedor(Proveedor proveedor){
        return new ProveedorResponseDTO(
                proveedor.getId(),
                proveedor.getNombre(),
                proveedor.getNit(),
                proveedor.getTelefono(),
                proveedor.getCorreo(),
                proveedor.getDireccion(),
                proveedor.isActivo()
        );
    }

    public static List<ProveedorResponseDTO> desdeProveedorLista(List<Proveedor> proveedores){
      return proveedores.stream()
                      .map(proveedor -> new ProveedorResponseDTO(
                              proveedor.getId(),
                              proveedor.getNombre(),
                              proveedor.getNit(),
                              proveedor.getTelefono(),
                              proveedor.getCorreo(),
                              proveedor.getDireccion(),
                              proveedor.isActivo()
                      ))
              .toList();
    }
}
