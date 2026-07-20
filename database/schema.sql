-- Script de creación de la base de datos para el servicio de gestión de usuarios
-- Municipalidad de la Comuna de La Florida
-- Ejecutar en la instancia de AWS RDS (PostgreSQL) antes de desplegar la aplicación.

CREATE TABLE IF NOT EXISTS usuarios (
    id BIGSERIAL PRIMARY KEY,
    rut VARCHAR(20),
    nombre VARCHAR(100),
    apellido VARCHAR(100),
    email VARCHAR(150),
    telefono VARCHAR(20),
    direccion VARCHAR(200)
);
