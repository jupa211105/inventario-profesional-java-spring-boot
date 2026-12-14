# Inventario Profesional - Java Spring Boot

API REST para la gestión de inventario, productos y proveedores, desarrollada con Java y Spring Boot. Incluye persistencia de datos en PostgreSQL y autenticación mediante JSON Web Tokens (JWT).

## Tecnologías utilizadas

- **Java 25**
- **Spring Boot 4.1.2**
- **Spring Data JPA**
- **PostgreSQL 18**
- **Hibernate**
- **Spring Security**
- **JWT (JSON Web Token)**
- **Maven**
- **JUnit 5**
- **Mockito**
- **BCrypt**

## Funcionalidades

### Gestión de productos
- Registrar productos.
- Consultar productos.
- Actualizar productos.
- Eliminar productos mediante eliminación lógica.
- Reactivar productos.
- Consultar productos por proveedor.

### Gestión de proveedores
- Registrar proveedores.
- Consultar proveedores.
- Actualizar proveedores.
- Desactivar y reactivar proveedores.
- Desactivar los productos asociados cuando se desactiva un proveedor.
- Validar que los productos estén asociados a proveedores activos.

### Autenticación y seguridad
- Registro de usuarios.
- Inicio de sesión.
- Generación y validación de tokens JWT.
- Protección de endpoints mediante Spring Security.
- Validación de tokens expirados o inválidos.
- Cierre de sesión mediante revocación de tokens.
- Cifrado de contraseñas mediante BCrypt.

### Validaciones y manejo de errores
- Validaciones mediante Jakarta Validation.
- Excepciones personalizadas.
- Manejo global de excepciones mediante `@RestControllerAdvice`.
- Respuestas HTTP según el tipo de error.

## Arquitectura

El proyecto utiliza una arquitectura por capas:

```text
src/main/java/com/inventario/inventarioprofesional/
│
├── component/
├── config/
├── controller/
├── dto/
├── exception/
├── model/
├── password/
├── repository/
├── security/
└── service/
```

Responsabilidades:

- **Controller:** recibe las peticiones HTTP y devuelve las respuestas.
- **Service:** contiene la lógica de negocio.
- **Repository:** gestiona el acceso a la base de datos.
- **Model:** contiene las entidades del sistema.
- **DTO:** define los objetos utilizados para recibir y responder información.
- **Security:** gestiona la generación, validación y autenticación mediante JWT.
- **Exception:** centraliza el manejo de errores.

## Requisitos previos

Antes de ejecutar el proyecto necesitas:

- Java JDK 25.
- PostgreSQL 18.
- IntelliJ IDEA u otro IDE compatible.
- Git.

## Configuración del proyecto

### 1. Clonar el repositorio

```bash
git clone https://github.com/jupa211105/inventario-profesional-java-spring-boot.git
```

### 2. Crear la base de datos

En PostgreSQL, crea una base de datos llamada:

```sql
CREATE DATABASE inventario_productos;
```

### 3. Configurar las variables de entorno

El proyecto utiliza variables de entorno para proteger las credenciales de conexión y la clave JWT.

Configura las siguientes variables:

```text
DB_USERNAME=tu_usuario_postgresql
DB_PASSWORD=tu_contraseña_postgresql
JWT_SECRET=tu_clave_secreta
```

La clave JWT debe tener al menos 32 bytes para la configuración HMAC utilizada.

### 4. Ejecutar la aplicación

Desde IntelliJ IDEA, configura las variables de entorno y ejecuta la clase:

```text
InventarioProfesionalApplication.java
```

La aplicación se ejecuta en:

```text
http://localhost:8082
```

La ruta base de los endpoints es:

```text
/inventario
```

## Pruebas

El proyecto incluye pruebas automatizadas utilizando:

- JUnit 5.
- Mockito.

## Autor

**Juan Pablo Hurtado Escobar**

GitHub: [jupa211105](https://github.com/jupa211105)

---

Proyecto desarrollado con fines de aprendizaje y fortalecimiento de habilidades en desarrollo backend con Java y Spring Boot.
