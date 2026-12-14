package com.inventario.inventarioprofesional.dto;

import com.inventario.inventarioprofesional.model.Producto;
import com.inventario.inventarioprofesional.model.Proveedor;

public class ProductoResponseDTO {

    private Long id;
    private String nombre;
    private double precio;
    private int stock;
    private Boolean activo;
    private Proveedor proveedor_id;

    public ProductoResponseDTO(){

    }

    public ProductoResponseDTO(Long id, String nombre, double precio, int stock, Boolean activo, Proveedor proveedor_id){
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock  = stock;
        this.activo = activo;
        this.proveedor_id = proveedor_id;
    }

    public void setId(Long id){ this.id = id;}

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public void setPrecio(double precio){
        this.precio = precio;
    }

    public void setStock(int stock){
        this.stock = stock;
    }

    public void setActivo(Boolean activo){ this.activo = activo; }

    public void setProveedor_id(Proveedor proveedor_id){ this.proveedor_id= proveedor_id; }

    public Long getId(){ return id; }

    public String getNombre(){
            return nombre;
        }

    public double getPrecio(){
            return precio;
        }

    public  int getStock(){
            return stock;
        }

    public Boolean  getActivo() { return activo; }

    public Proveedor getProveedor_id(){
        return proveedor_id;
    }



    public static  ProductoResponseDTO desdeProducto(Producto producto){
        return  new ProductoResponseDTO(
                producto.getId(),
                producto.getNombre(),
                producto.getPrecio(),
                producto.getStock(),
                producto.isActivo(),
                producto.getProveedor()
        );
    }
}



