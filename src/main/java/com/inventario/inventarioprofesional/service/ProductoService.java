package com.inventario.inventarioprofesional.service;

import com.inventario.inventarioprofesional.exception.ErrorOperacionException;
import com.inventario.inventarioprofesional.exception.ProveedorProductoDesactivado;
import com.inventario.inventarioprofesional.exception.RecursoNoEncontradoException;
import com.inventario.inventarioprofesional.model.Producto;
import com.inventario.inventarioprofesional.model.Proveedor;
import com.inventario.inventarioprofesional.repository.ProductoRepository;
import com.inventario.inventarioprofesional.repository.ProveedorRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final ProveedorRepository proveedorRepository;

    public ProductoService(ProductoRepository productoRepository, ProveedorRepository proveedorRepository) {
        this.productoRepository = productoRepository;
        this.proveedorRepository = proveedorRepository;
    }

    @Transactional
    public Producto guardarProducto(Producto producto) {
        try {
            Proveedor proveedorEncontrado = producto.getProveedor();
            if (!proveedorEncontrado.isActivo()) {
                throw new ProveedorProductoDesactivado("El proveedor se encuentra desactivado");
            }

            return productoRepository.saveAndFlush(producto);
        } catch (DataIntegrityViolationException e) {
            throw new ErrorOperacionException("Error al insertar el producto en la base de datos", e);
        }

    }

    @Transactional(readOnly = true)
    public List<Producto> listarProductos() {
       List<Producto> productos =  productoRepository.findByActivoTrue();
        if(productos.isEmpty()){
            throw  new RecursoNoEncontradoException("No hay productos encontrados");
        }
        return productos;
    }

    @Transactional(readOnly = true)
    public List<Producto> listarProductosInactivos(){
        List<Producto> productos = productoRepository.findByActivoFalse();
        if (productos.isEmpty()){
            throw new RecursoNoEncontradoException("No hay productos inactivos encontrados");
        }
        return productos;
    }

    @Transactional(readOnly = true)
    public Producto listarProducto(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() ->
                        new RecursoNoEncontradoException("Producto no encontrado"));

    }

    @Transactional
    public Producto actualizarProducto(Long id, Producto datosNuevos) {
        try {

            Producto producto = productoRepository.findById(id)
                    .orElseThrow(() ->
                            new RecursoNoEncontradoException("Producto no encontrado al momento de actualizar"));

            Proveedor proveedor = proveedorRepository.findById(
                    datosNuevos.getProveedor().getId()
            ).orElseThrow(() ->
                    new RecursoNoEncontradoException("Proveedor no encontrado al momento de actualizar"));


            if (!proveedor.isActivo()) {
                throw new ProveedorProductoDesactivado("Proveedor ser encuentra desactivado al momento de actualizar");
            }


            producto.setNombre(datosNuevos.getNombre());
            producto.setPrecio(datosNuevos.getPrecio());
            producto.setStock(datosNuevos.getStock());
            producto.setActivo(datosNuevos.isActivo());
            producto.setProveedor(datosNuevos.getProveedor());

            return productoRepository.saveAndFlush(producto);
        }
        catch(DataIntegrityViolationException e) {
            throw new ErrorOperacionException("Error al actualizar el producto en la base de datos", e);
        }
    }

    @Transactional
    public void eliminarProducto(Long id) {
        try {
            Producto producto = productoRepository.findById(id)
                    .orElseThrow(() ->
                            new RecursoNoEncontradoException("Producto no encontrado al momento de eliminar"));

            if(!producto.isActivo()){
                throw new ProveedorProductoDesactivado("Producto se encuentra ya desactivado");
            }

            producto.setActivo(false);
            productoRepository.saveAndFlush(producto);
        }
        catch (DataIntegrityViolationException e) {
            throw new ErrorOperacionException("Error al eliminar el producto en la base de datos", e);
        }
    }

    @Transactional
    public void reactivarProducto(Long id){
        try {
            Producto producto = productoRepository.findById(id)
                    .orElseThrow(() ->
                            new RecursoNoEncontradoException("Producto no encontrado al momento de reactivar"));

            if (producto.isActivo()){
                throw new ProveedorProductoDesactivado("Producto se encuentra actualmente activo");
            }
            if (!producto.getProveedor().isActivo()){
                throw new ProveedorProductoDesactivado("El producto no se puede activar porque su proveedor esta inactivo");
            }

            producto.setActivo(true);
            productoRepository.saveAndFlush(producto);
        }
        catch (DataIntegrityViolationException e){
            throw new ErrorOperacionException("Error al reactivar el producto en la base de datos", e);
        }
    }
}
