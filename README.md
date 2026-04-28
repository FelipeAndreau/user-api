# User Authentication API

Esta es una API REST desarrollada con **Spring Boot** que permite gestionar un sistema básico de registro y autenticación de usuarios de forma segura.

## ¿Qué se hizo?
Se construyó un sistema de backend que:
1.  **Registra Usuarios**: Valida que el email sea real, que la contraseña sea segura (mínimo 8 caracteres) y que el usuario no exista previamente.
2.  **Hashea Contraseñas**: Usa el algoritmo **BCrypt** para que las contraseñas nunca se guarden como texto plano en la base de datos.
3.  **Autentica (Login)**: Compara las credenciales ingresadas contra los hashes guardados en **MySQL**.
4.  **Usa DTOs**: Separa la lógica de la base de datos de lo que recibe y envía el cliente para mayor seguridad.

## Tecnologías
*   **Java 17** & **Spring Boot 3.2.5**
*   **Spring Data JPA** (Persistencia)
*   **MySQL** (Base de Datos)
*   **Spring Security** (Hashing con BCrypt)
