-- =========================================
-- Base de Datos: TIENDA
-- Descripción:
-- Sistema básico de tienda con usuarios,
-- productos y gestión de pedidos.
-- =========================================

-- Eliminar base de datos si existe
DROP DATABASE IF EXISTS tienda;

-- Crear base de datos
CREATE DATABASE tienda;

-- Seleccionar base de datos
USE tienda;

-- =========================================
-- TABLA: usuarios
-- =========================================
CREATE TABLE usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    correo VARCHAR(100) NOT NULL
);

-- =========================================
-- TABLA: productos
-- =========================================
CREATE TABLE productos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    precio DECIMAL(10,2) NOT NULL
);

-- =========================================
-- TABLA: pedidos
-- =========================================
CREATE TABLE pedidos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    usuario_id INT NOT NULL,
    fecha DATE NOT NULL,

    CONSTRAINT fk_pedidos_usuarios
        FOREIGN KEY (usuario_id)
        REFERENCES usuarios(id)
);

-- =========================================
-- TABLA: detalle_pedido
-- =========================================
CREATE TABLE detalle_pedido (
    id INT AUTO_INCREMENT PRIMARY KEY,
    pedido_id INT NOT NULL,
    producto_id INT NOT NULL,
    cantidad INT NOT NULL,

    CONSTRAINT fk_detalle_pedido_pedidos
        FOREIGN KEY (pedido_id)
        REFERENCES pedidos(id),

    CONSTRAINT fk_detalle_pedido_productos
        FOREIGN KEY (producto_id)
        REFERENCES productos(id)
);