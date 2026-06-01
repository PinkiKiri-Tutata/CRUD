DROP DATABASE tienda;
CREATE DATABASE tienda;
USE tienda;

-- 1. TABLA ROLES
CREATE TABLE roles (
    ID_Rol INT AUTO_INCREMENT PRIMARY KEY,
    Nombre_Rol VARCHAR(50) NOT NULL UNIQUE
);

-- Insertar roles básicos por defecto
INSERT INTO roles (Nombre_Rol) VALUES ('ADMIN'), ('USUARIO');

-- 2. TABLA USUARIOS
CREATE TABLE usuarios (
    ID_Usuario INT AUTO_INCREMENT PRIMARY KEY,
    Nombre VARCHAR(100) NOT NULL UNIQUE,
    Contrasena VARCHAR(255) NOT NULL,
    ID_Rol INT NOT NULL,
    FOREIGN KEY (ID_Rol) REFERENCES roles(ID_Rol)
);

-- Insertar usuario administrador por defecto
INSERT INTO usuarios (Nombre, Contrasena, ID_Rol) VALUES ('admin', '1234', 1);

-- 3. TABLA PRODUCTOS (Para el CRUD)
CREATE TABLE productos (
    ID_Producto INT AUTO_INCREMENT PRIMARY KEY,
    Nombre_Producto VARCHAR(100) NOT NULL,
    Descripcion_Producto TEXT,
    Cantidad INT NOT NULL DEFAULT 0
);