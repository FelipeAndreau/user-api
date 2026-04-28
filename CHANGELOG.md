# Changelog

Todas las novedades y cambios de este proyecto se documentan en este archivo.

## [v1.1.0] - 2026-04-28 (Actual)
### Agregado
- Implementación de **DTOs** (`UserRequestDTO` y `UserResponseDTO`) para el flujo de datos.
- Validaciones en tiempo real para formato de email y longitud de clave.

### Cambiado
- Refactorización del controlador para devolver objetos de respuesta seguros (sin contraseña).

## [v1.0.0] - 2026-04-28
### Agregado
- Estructura base del proyecto con Spring Boot 3.
- Entidad `User` con persistencia en MySQL.
- Hashing de contraseñas con **BCrypt**.
- Endpoints de autenticación (/register y /login).
