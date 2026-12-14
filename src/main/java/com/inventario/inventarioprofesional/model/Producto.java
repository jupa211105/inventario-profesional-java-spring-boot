package com.inventario.inventarioprofesional.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "productos")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @Column(name = "precio", nullable = false)
    private double precio;

    @Column(name = "stock", nullable = false)
    private int stock;

    @Column(name = "activo", nullable = false)
    private boolean activo;

    @ManyToOne
    @JoinColumn(name = "proveedor_id", nullable = false)
    private Proveedor proveedor;


    public Producto(){

    }

    public Producto(Long id, String nombre, double precio, int stock, Proveedor proveedor){
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.proveedor = proveedor;
    }

    public Producto(String nombre, double precio, int stock, boolean activo,  Proveedor proveedor){
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.activo = activo;
        this.proveedor = proveedor;
    }



    public Long getId(){
        return id;
    }

    public String getNombre(){
        return nombre;
    }

    public double getPrecio(){
        return  precio;
    }

    public int getStock(){
        return stock;
    }

    public boolean isActivo(){ return activo; }

    public Proveedor getProveedor(){ return  proveedor; }


    public void setId(Long id){
        this.id = id;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public void setPrecio(double precio){
        this.precio = precio;
    }

    public void setStock(int stock){
        this.stock = stock;
    }

    public void setActivo(boolean activo) { this.activo = activo; }

    public  void setProveedor(Proveedor proveedor){ this.proveedor = proveedor; }
}
