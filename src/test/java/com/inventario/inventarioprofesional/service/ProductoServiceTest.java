package com.inventario.inventarioprofesional.service;
import com.inventario.inventarioprofesional.exception.ProveedorProductoDesactivado;
import com.inventario.inventarioprofesional.exception.RecursoNoEncontradoException;
import com.inventario.inventarioprofesional.model.Producto;
import com.inventario.inventarioprofesional.model.Proveedor;
import com.inventario.inventarioprofesional.repository.ProductoRepository;
import com.inventario.inventarioprofesional.repository.ProveedorRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
class ProductoServiceTest {

    @Mock
    private ProductoRepository productoRepository;

    @Mock
    private ProveedorRepository proveedorRepository;

    @InjectMocks
    private ProductoService productoService;

    @Test
    void guardarProductoCorrectamente(){

        // Arrange
        Proveedor proveedor = mock(Proveedor.class);
        when(proveedor.isActivo()).thenReturn(true);

        Producto producto = mock(Producto.class);
        when(producto.getProveedor()).thenReturn(proveedor);

        when(productoRepository.saveAndFlush(producto))
                .thenReturn(producto);

        // Act
        Producto resultado = productoService.guardarProducto(producto);

        // Assert
        assertNotNull(resultado);
        assertSame(producto, resultado);

        verify(productoRepository, times(1)).saveAndFlush(producto);
    }

    @Test
    void guardarProductoConProveedorInactivo(){

        Proveedor proveedor = mock(Proveedor.class);
        when(proveedor.isActivo()).thenReturn(false);

        Producto producto = mock(Producto.class);
        when(producto.getProveedor()).thenReturn(proveedor);


        assertThrows(
                ProveedorProductoDesactivado.class,
                ()-> productoService.guardarProducto(producto)
        );
    }

    @Test
    void listarProducto(){

        Producto producto = mock(Producto.class);
        Long id = 1L;

        when(productoRepository.findById(id)).thenReturn(Optional.of(producto));

        Producto resultado = productoService.listarProducto(id);

        assertNotNull(resultado);
        assertSame(resultado, producto);

        verify(productoRepository, times(1)).findById(id);

    }

    @Test
    void listarProductoInexistente(){
        Long id = 1L;

        when(productoRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(
            RecursoNoEncontradoException.class,
                () -> productoService.listarProducto(id)
        );

        verify(productoRepository, times(1)).findById(id);
    }

    @Test
    void actualizarProducto(){
        Producto producto = mock(Producto.class);
        Producto datosNuevos = mock(Producto.class);
        Proveedor proveedor = mock(Proveedor.class);
        Long id = 1L;

        when(productoRepository.findById(id)).thenReturn(Optional.of(producto));

        when(datosNuevos.getProveedor()).thenReturn((proveedor));
        when(proveedor.getId()).thenReturn(id);

        when(proveedorRepository.findById(id)).thenReturn(Optional.of(proveedor));

        when(proveedor.isActivo()).thenReturn(true);

        when(datosNuevos.getNombre()).thenReturn("Teclado");
        when(datosNuevos.getPrecio()).thenReturn(5000.00);
        when(datosNuevos.getStock()).thenReturn(10);
        when(datosNuevos.isActivo()).thenReturn(true);


        when(productoRepository.saveAndFlush(producto))
                .thenReturn(producto);

         Producto resultado = productoService.actualizarProducto(id, datosNuevos);

         assertNotNull(resultado);
         assertSame(resultado, producto);

         verify(productoRepository, times(1)).saveAndFlush(producto);

    }
    @Test
    void actualizarProductoNoEncontrado(){
        Producto producto = mock(Producto.class);
        Producto datosNuevos = mock(Producto.class);
        Proveedor proveedor = mock(Proveedor.class);
        Long id = 1L;

        when(productoRepository.findById(id)).thenReturn(Optional.of(producto));

        when(datosNuevos.getProveedor()).thenReturn((proveedor));
        when(proveedor.getId()).thenReturn(id);

        when(proveedorRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(RecursoNoEncontradoException.class,
                () -> productoService.actualizarProducto(id, datosNuevos));

        verify(productoRepository, never()).saveAndFlush(producto);
    }
    @Test
    void actualizarProductoProveedorInactivo(){
        Producto producto = mock(Producto.class);
        Producto datosNuevos = mock(Producto.class);
        Proveedor proveedor = mock(Proveedor.class);
        Long id = 1L;

        when(productoRepository.findById(id)).thenReturn(Optional.of(producto));

        when(datosNuevos.getProveedor()).thenReturn((proveedor));
        when(proveedor.getId()).thenReturn(id);

        when(proveedorRepository.findById(id)).thenReturn(Optional.of(proveedor));
        when(proveedor.isActivo()).thenReturn(false);

        assertThrows(ProveedorProductoDesactivado.class,
                () -> productoService.actualizarProducto(id, datosNuevos));

        verify(productoRepository, never()).saveAndFlush(producto);
    }

    @Test
    void eliminarProducto(){
        Producto producto = mock(Producto.class);
        Long id = 1L;
        when(productoRepository.findById(id)).thenReturn(Optional.of(producto));

        when(producto.isActivo()).thenReturn(true);

        productoService.eliminarProducto(id);

        verify(productoRepository, times(1)).saveAndFlush(producto);

    }

}
