package com.inventario.inventarioprofesional.repository;

import com.inventario.inventarioprofesional.model.Producto;
import com.inventario.inventarioprofesional.model.Proveedor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    List<Producto> findByProveedorId(Long id);
    List<Producto> findByActivoTrue();
    List<Producto> findByActivoFalse();

}

