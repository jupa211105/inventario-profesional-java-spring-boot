package com.inventario.inventarioprofesional.service;

import com.inventario.inventarioprofesional.exception.*;
import com.inventario.inventarioprofesional.model.Producto;
import com.inventario.inventarioprofesional.model.Proveedor;
import com.inventario.inventarioprofesional.repository.ProductoRepository;
import com.inventario.inventarioprofesional.repository.ProveedorRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProveedorService {
    private final ProveedorRepository proveedorRepository;
    private final ProductoRepository productoRepository;

    public ProveedorService(ProveedorRepository proveedorRepository, ProductoRepository productoRepository){ this.proveedorRepository = proveedorRepository; this.productoRepository = productoRepository; }

    @Transactional
    public Proveedor guardarProveedor(Proveedor proveedor){
        try {
            if(proveedorRepository.existsByCorreo(proveedor.getCorreo())){
                throw new CorreoDuplicadoException(
                        "El correo ya esta registrado. Por favor, ingrese otro correo."
                );
            }

            return proveedorRepository.saveAndFlush(proveedor);
        }
        catch (DataIntegrityViolationException e){
            throw new ErrorOperacionException("Error al insertar el proveedor en la base de datos", e);
        }
    }

    @Transactional(readOnly = true)
    public List<Proveedor> listarProveedores(){
        List<Proveedor> proveedores = proveedorRepository.findAll();

        if (proveedores.isEmpty()){
            throw new RecursoNoEncontradoException("No hay proveedores encontrados");
        }
        return proveedores;
    }


    @Transactional(readOnly = true)
    public Proveedor listarProveedor(Long id){
        return proveedorRepository.findById(id)
                .orElseThrow(() ->
                        new RecursoNoEncontradoException("Proveedor no encontrado"));
    }

    @Transactional
    public Proveedor actualizarProveedor(Long id, Proveedor proveedor) {
        try {
            Proveedor proveedorEncontrado = proveedorRepository.findById(id)
                    .orElseThrow(() ->
                            new RecursoNoEncontradoException("Proveedor no encontrado al momento de actualizar"));


            boolean correoExiste = proveedorRepository
                    .existsByCorreoAndIdNot(proveedor.getCorreo(), id);

            if (correoExiste) {
                throw  new CorreoDuplicadoException(
                        "El correo ya está registrado. Por favor, ingrese otro correo."
                );
            }


            proveedorEncontrado.setNombre(proveedor.getNombre());
            proveedorEncontrado.setCorreo(proveedor.getCorreo());
            proveedorEncontrado.setDireccion(proveedor.getDireccion());
            proveedorEncontrado.setNit(proveedor.getNit());
            proveedorEncontrado.setTelefono(proveedor.getTelefono());

            return proveedorRepository.save(proveedorEncontrado);
        }
        catch (DataIntegrityViolationException e){
            throw new ErrorOperacionException("Error al actualizar el proveedor en la base de datos", e);
        }
    }

    @Transactional
    public void eliminarProveedor(Long id) {
        try {
            Proveedor proveedor = proveedorRepository.findById(id)
                    .orElseThrow(() ->
                            new RecursoNoEncontradoException("Proveedor no encontrado al momento de eliminar"));

            if (!proveedor.isActivo()) {
                throw  new ProveedorProductoDesactivado("Proveedor se encuentra inactivo ya");
            }

            List<Producto> productos = productoRepository.findByProveedorId(id);
            productos.forEach(producto -> producto.setActivo(false));

            productoRepository.saveAll(productos);
            proveedor.setActivo(false);
            proveedorRepository.save(proveedor);

        }
        catch (DataIntegrityViolationException e){
            throw new ErrorOperacionException("Error al eliminar el proveedor en la base de datos", e);
        }
    }

    @Transactional
    public void reactivarProveedor(Long id){
        try {
           Proveedor proveedor = proveedorRepository.findById(id)
                   .orElseThrow(() ->
                           new RecursoNoEncontradoException("Proveedor no encontrado al momento de reactivar"));

           if (proveedor.isActivo()){
               throw new ProveedorProductoDesactivado("Proveedor se encuentra activo actualmente");
           }
           proveedor.setActivo(true);

           proveedorRepository.saveAndFlush(proveedor);
        }
        catch (DataIntegrityViolationException e){
            throw new ErrorOperacionException("Error al reactivar el proveedor en la base de datos", e);
        }
    }
}
