package com.inventario.inventarioprofesional.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "proveedor")
public class Proveedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre", nullable = false, length = 250)
    private String nombre;

    @Column(name = "nit", nullable = false, length = 250)
    private String nit;

    @Column(name = "telefono", nullable = false, length = 50)
    private String telefono;

    @Column(name = "correo", unique = true, nullable = false, length = 100)
    private String correo;

    @Column(name = "direccion", nullable = false, length = 250)
    private String direccion;

    @Column(name = "activo", nullable = false)
    private boolean  activo;

    @OneToMany(mappedBy = "proveedor")
    @JsonIgnore
    private List<Producto> productos;

    public Proveedor(){

    }

    public Proveedor(String nombre, String nit, String telefono, String correo, String direccion, boolean activo){
        this.nombre = nombre;
        this.nit = nit;
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
        this.activo = activo;
    }




    public Proveedor(Long id, String nombre, String nit, String telefono, String correo, String direccion, boolean activo, List<Producto> productos){
        this.id = id;
        this.nombre = nombre;
        this.nit = nit;
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
        this.productos = productos;
    }

    public Long getId(){ return id; }

    public String getNombre(){ return  nombre; }

    public String getNit(){ return  nit; }

    public String getTelefono(){ return  telefono; }

    public String getCorreo(){ return  correo; }

    public String getDireccion(){ return  direccion; }

    public boolean isActivo(){ return activo; }


    @JsonIgnore
    public List<Producto> getListProductos(){ return  productos; }

    public void setId(Long id){
        this.id = id;
    }

    public void setNombre(String nombre){ this.nombre = nombre; }

    public void setNit(String nit){ this.nit= nit; }

    public void setTelefono(String telefono){ this.telefono = telefono; }

    public void setCorreo(String correo){ this.correo = correo; }

    public void setDireccion(String direccion){ this.direccion = direccion; }

    public void setActivo(boolean activo){ this.activo = activo; }

    public  void setProductos(List<Producto> productos ){ this.productos = productos; }



}
