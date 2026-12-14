package com.inventario.inventarioprofesional.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public class ProductoRequestDTO {
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @Positive(message = "El precio debe ser positivo")
    private double precio;

    @PositiveOrZero(message = "El stock no puede ser negativo")
    private int stock;

    @NotNull(message = "El estado es obligatorio")
    private Boolean activo;

    @NotNull(message = "El proveedor es obligatorio")
    @Positive(message = "El ID del proveedor debe ser positivo")
    private Long proveedor_id;

    public ProductoRequestDTO(){

    }

    public ProductoRequestDTO(String nombre, double precio, int stock, Boolean activo, Long proveedor_id){
        this.nombre = nombre;
        this.precio = precio;
        this.stock  = stock;
        this.activo = activo;
        this.proveedor_id = proveedor_id;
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

    public void setActivo(Boolean activo) { this.activo = activo;}

    public void setProveedor_id(Long proveedor_id){ this.proveedor_id = proveedor_id; }

    public String getNombre(){
        return nombre;
    }

    public double getPrecio(){
        return precio;
    }

    public  int getStock(){
        return stock;
    }

    public Boolean getActivo(){ return  activo;}

    public Long getProveedor_id(){ return proveedor_id;}
}
