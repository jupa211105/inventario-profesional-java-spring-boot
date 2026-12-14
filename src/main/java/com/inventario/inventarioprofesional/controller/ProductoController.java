package com.inventario.inventarioprofesional.controller;


import com.inventario.inventarioprofesional.dto.*;
import com.inventario.inventarioprofesional.model.Producto;
import com.inventario.inventarioprofesional.model.Proveedor;
import com.inventario.inventarioprofesional.model.TokenRevocados;
import com.inventario.inventarioprofesional.model.Usuario;
import com.inventario.inventarioprofesional.security.*;
import com.inventario.inventarioprofesional.service.ProductoService;
import com.inventario.inventarioprofesional.service.ProveedorService;
import com.inventario.inventarioprofesional.service.TokenRevocadosService;
import com.inventario.inventarioprofesional.service.UsuarioService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.context.annotation.Bean;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.inventario.inventarioprofesional.security.*;

import java.util.*;


@RestController
@RequestMapping("/inventario")
public class ProductoController {

    private final ProductoService productoService;
    private final ProveedorService proveedorService;
    private  final UsuarioService usuarioService;
    private final TokenRevocadosService tokenRevocadosService;
    private final JwtService jwtService;

    public ProductoController(ProductoService productoService, ProveedorService proveedorService, UsuarioService usuarioService, TokenRevocadosService tokenRevocadosService, JwtService jwtService) {

        this.productoService = productoService;
        this.proveedorService = proveedorService;
        this.usuarioService = usuarioService;
        this.tokenRevocadosService = tokenRevocadosService;
        this.jwtService = jwtService;

    }

    private void validarToken(String authorization){
        String token = authorization.substring(7);
        String jti = jwtService.obtenerJti(token);
        TokenRevocados tokenRevocados = new TokenRevocados(jti);
        tokenRevocadosService.validarTokenRevocado(tokenRevocados);

    }



    @PostMapping("/usuario/auth/registro")
    public ResponseEntity<Map<String, Object>> registrarUsuario(@Valid @RequestBody UsuarioRequestDTO usuarioRequestDTO){
        Map<String, Object> respuesta = new LinkedHashMap<>();

        Usuario usuario = new Usuario(
                usuarioRequestDTO.getNombre(),
                usuarioRequestDTO.getCorreo(),
                usuarioRequestDTO.getPassword()
        );

        usuarioService.registrarUsuario(usuario);

        respuesta.put("success", true);
        respuesta.put("message", "Usuario registrado correctamente");

        return ResponseEntity.status(201).body(respuesta);
    }

    @PostMapping("/usuario/auth/login")
    public ResponseEntity<Map<String, Object>>  loginUsuario(@Valid  @RequestBody LoginRequestDTO loginRequestDTO){
       Map<String, Object> respuesta = new LinkedHashMap<>();

       String token = usuarioService.autenticarUsuario(loginRequestDTO.getCorreo(), loginRequestDTO.getPassword());

       respuesta.put("success", true);
       respuesta.put("message", "Usuario autenticado, bienvenido.");
       respuesta.put("token", token);
       return ResponseEntity.status(200).body(respuesta);
    }

    @GetMapping("/usuario/listarUsuario")
    public ResponseEntity<Map<String, Object>> listarUsuario(@RequestHeader("Authorization")  String authorization, @RequestParam String correo){
        validarToken(authorization);


        Map<String, Object> respuesta = new LinkedHashMap<>();

        Usuario usuario = usuarioService.listarUsuario(correo);

        respuesta.put("success", true);
        respuesta.put("message", "Usuario encontrado");
        respuesta.put("usuario", UsuarioResponseDTO.desdeUsuario(usuario));

        return ResponseEntity.status(200).body(respuesta);
    }

    @PostMapping("/usuario/auth/logout")
    public ResponseEntity<Map<String, Object>>  cerrarSesion(@RequestHeader("Authorization")  String authorization){

        String token = authorization.substring(7);
        String jti = jwtService.obtenerJti(token);
        TokenRevocados tokenRevocados = new TokenRevocados(jti);
        tokenRevocadosService.validarTokenRevocado(tokenRevocados);


        tokenRevocadosService.revocarToken(tokenRevocados);

        Map<String, Object> respuesta = new LinkedHashMap<>();
        respuesta.put("success", true);
        respuesta.put("message", "La sesion ha sido cerrada");

        return ResponseEntity.status(200).body(respuesta);
    }



    @PostMapping("/productos/registrar")
    public ResponseEntity<Map<String, Object>> registrarProducto(@RequestHeader("Authorization")  String authorization, @Valid  @RequestBody ProductoRequestDTO productoRequestDTO) {
        validarToken(authorization);

        LinkedHashMap<String, Object> respuesta = new LinkedHashMap<>();

        Proveedor proveedorEncontrado = proveedorService.listarProveedor(productoRequestDTO.getProveedor_id());

        Producto producto = new Producto(
                productoRequestDTO.getNombre(),
                productoRequestDTO.getPrecio(),
                productoRequestDTO.getStock(),
                productoRequestDTO.getActivo(),
                proveedorEncontrado
        );


        Producto productoGuardado = productoService.guardarProducto(producto);

        respuesta.put("success", true);
        respuesta.put("message", "Producto registrado correctamente");
        respuesta.put("data", ProductoResponseDTO.desdeProducto(productoGuardado));

        return ResponseEntity.status(201).body(respuesta);
    }



    @GetMapping({"/productos/listarProductos", "/productos/listarProductos/{id}"})
    public ResponseEntity<Map<String, Object>> listarProductos(@RequestHeader("Authorization")  String authorization, @PathVariable(required = false) Long id) {
        validarToken(authorization);

        LinkedHashMap<String, Object> respuesta = new LinkedHashMap<>();
        List<Producto> productos;


        if (id == null) {
            productos = productoService.listarProductos();

            List<ProductoResponseDTO> productosDTO = productos.stream()
                    .map(ProductoResponseDTO::desdeProducto)
                    .toList();

            respuesta.put("success", true);
            respuesta.put("message", "Productos encontrados");
            respuesta.put("data", productosDTO);

            return ResponseEntity.status(200).body(respuesta);
        }
        else {
            Producto producto;
            producto = productoService.listarProducto(id);


            respuesta.put("success", true);
            respuesta.put("message", "Producto encontrado");
            respuesta.put("data", ProductoResponseDTO.desdeProducto(producto));

            return ResponseEntity.status(200).body(respuesta);
        }
    }

    @GetMapping("/productos/listarInactivos")
    public ResponseEntity<Map<String, Object>> listarInactivos(@RequestHeader("Authorization")  String authorization){
        validarToken(authorization);

        Map<String, Object> respuesta = new LinkedHashMap<>();
        List<Producto> productos;

        productos = productoService.listarProductosInactivos();


        List<ProductoResponseDTO> productoResponseDTOS = productos.stream()
                .map(ProductoResponseDTO:: desdeProducto)
                .toList();

        respuesta.put("success", true);
        respuesta.put("message", "Productos inactivos encontrados");
        respuesta.put("productos", productoResponseDTOS);

        return ResponseEntity.status(200).body(respuesta);
    }

    @PutMapping("/productos/actualizar/{id}")
    public ResponseEntity<Map<String, Object>> actualizarProductos(@RequestHeader("Authorization")  String authorization, @PathVariable Long id, @Valid @RequestBody ProductoRequestDTO productoRequestDTO) {
        validarToken(authorization);

        Map<String, Object> respuesta = new LinkedHashMap<>();
        Producto producto;

        Proveedor proveedorEncontrado = proveedorService.listarProveedor(productoRequestDTO.getProveedor_id());

        producto = new Producto(
                productoRequestDTO.getNombre(),
                productoRequestDTO.getPrecio(),
                productoRequestDTO.getStock(),
                productoRequestDTO.getActivo(),
                proveedorEncontrado
        );

        Producto productoActualizado = productoService.actualizarProducto(id, producto);


        respuesta.put("success", true);
        respuesta.put("message", "Producto actualizado correctamente");
        respuesta.put("data", ProductoResponseDTO.desdeProducto(productoActualizado));

        return ResponseEntity.status(200).body(respuesta);
    }

    @DeleteMapping("/productos/eliminar/{id}")
    public ResponseEntity<Map<String, Object>> eliminarProducto(@RequestHeader("Authorization")  String authorization, @PathVariable Long id) {
        validarToken(authorization);

        Map<String, Object> respuesta = new LinkedHashMap<>();

        productoService.eliminarProducto(id);

        respuesta.put("success", true);
        respuesta.put("message", "Producto eliminado correctamente");
        respuesta.put("Id", id);

        return ResponseEntity.status(200).body(respuesta);
    }

    @PatchMapping("/productos/reactivarProducto/{id}")
    public ResponseEntity<Map<String, Object>> reactivarProducto(@RequestHeader("Authorization")  String authorization, @PathVariable Long id){
        validarToken(authorization);

        Map<String, Object> respuesta = new LinkedHashMap<>();

        productoService.reactivarProducto(id);

        respuesta.put("success", true);
        respuesta.put("message", "Producto reactivado correctamente");
        respuesta.put("id", id);


        return ResponseEntity.status(200).body(respuesta);
    }

    @PostMapping("/proveedor/registrar")
    public ResponseEntity<Map<String, Object>> registarProveedor( @RequestHeader("Authorization")  String authorization, @Valid @RequestBody ProveedorRequestDTO proveedorRequestDTO) {
        validarToken(authorization);

        Map<String, Object> respuesta = new LinkedHashMap<>();


        Proveedor proveedorNuevo = new Proveedor(
                proveedorRequestDTO.getNombre(),
                proveedorRequestDTO.getNit(),
                proveedorRequestDTO.getTelefono(),
                proveedorRequestDTO.getCorreo(),
                proveedorRequestDTO.getDireccion(),
                proveedorRequestDTO.getActivo()
        );

        Proveedor proveedorGuardado = proveedorService.guardarProveedor(proveedorNuevo);

        respuesta.put("success", true);
        respuesta.put("message", "Proveedor creado correctamente");
        respuesta.put("Proveedor", ProveedorResponseDTO.desdeProveedor(proveedorGuardado));

        return ResponseEntity.status(201).body(respuesta);
    }

    @GetMapping({"/proveedor/listarProveedor", "/proveedor/listarProveedor/{id}"})
    public ResponseEntity<Map<String, Object>> listarProveedores(@RequestHeader("Authorization")  String authorization, @PathVariable(required = false) Long id) {
        validarToken(authorization);

        Map<String, Object> respuesta = new LinkedHashMap<>();

        if (id == null) {
            List<Proveedor> listaProveedores = proveedorService.listarProveedores();

            if (!listaProveedores.isEmpty()) {
                respuesta.put("success", true);
                respuesta.put("message", "Proveedores encontrados");
                respuesta.put("proveedores", ProveedorResponseDTO.desdeProveedorLista(listaProveedores));

                return ResponseEntity.status(200).body(respuesta);
            }
        }

        Proveedor proveedorEncontrado = proveedorService.listarProveedor(id);

        respuesta.put("success", true);
        respuesta.put("message", "Proveedor encontrado");
        respuesta.put("proveedor", ProveedorResponseDTO.desdeProveedor(proveedorEncontrado));

        return ResponseEntity.status(200).body(respuesta);
    }

    @PutMapping("/proveedor/actualizar/{id}")
    public ResponseEntity<Map<String, Object>> actualizarProveedor(@RequestHeader("Authorization")  String authorization, @PathVariable Long id, @Valid @RequestBody ProveedorRequestDTO proveedorRequestDTO) {
        validarToken(authorization);

        Map<String, Object> respuesta = new LinkedHashMap<>();

        Proveedor proveedorActualizar = new Proveedor(
                proveedorRequestDTO.getNombre(),
                proveedorRequestDTO.getNit(),
                proveedorRequestDTO.getTelefono(),
                proveedorRequestDTO.getCorreo(),
                proveedorRequestDTO.getDireccion(),
                proveedorRequestDTO.getActivo()
        );

        Proveedor proveedorActualizado = proveedorService.actualizarProveedor(id, proveedorActualizar);


        respuesta.put("success", true);
        respuesta.put("message", "Proveedor actualizado correctamente");
        respuesta.put("proveedor", ProveedorResponseDTO.desdeProveedor(proveedorActualizado));

        return ResponseEntity.status(200).body(respuesta);
    }

    @DeleteMapping("/proveedor/eliminar/{id}")
    public ResponseEntity<Map<String, Object>> eliminarProveedor(@RequestHeader("Authorization")  String authorization, @PathVariable Long id) {
        validarToken(authorization);

        Map<String, Object> respuesta = new LinkedHashMap<>();

        proveedorService.eliminarProveedor(id);

        respuesta.put("success", true);
        respuesta.put("message", "Proveedor eliminado correctamente");
        respuesta.put("Id", id);

        return ResponseEntity.status(200).body(respuesta);

    }

    @PatchMapping("/proveedor/reactivarProveedor/{id}")
    public ResponseEntity<Map<String, Object>> reactivarProveedor(@RequestHeader("Authorization")  String authorization, @PathVariable Long id){
        validarToken(authorization);

        Map<String, Object> respuesta = new LinkedHashMap<>();

        proveedorService.reactivarProveedor(id);

        respuesta.put("success", true);
        respuesta.put("message", "Proveedor reactivado correctamente");
        respuesta.put("id", id);

        return ResponseEntity.status(200).body(respuesta);
    }
}