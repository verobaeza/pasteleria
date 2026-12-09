-- DROP DATABASE pasteleria;
CREATE DATABASE pasteleria;

USE pasteleria;

CREATE TABLE tipo (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(20) NOT NULL
);

CREATE TABLE cliente (
     rut VARCHAR(12) PRIMARY KEY,
     nombreCompleto VARCHAR(100) NOT NULL,
     telefono VARCHAR(15)
);

CREATE TABLE producto (
      codigo VARCHAR(7) PRIMARY KEY,
      nombre VARCHAR(100) NOT NULL,
      cantidad INT NOT NULL,
      precioBase DECIMAL(10,2) NOT NULL,
      id_tipo INT NOT NULL,
      rut_cliente VARCHAR(12) NOT NULL,
      relleno VARCHAR(20),
      masa VARCHAR(50),
      cobertura VARCHAR(50),
      conCajaRegalo BOOLEAN
);

-- Llaves foráneas
ALTER TABLE producto
    ADD CONSTRAINT fk_producto_tipo
        FOREIGN KEY (id_tipo) REFERENCES tipo(id);

ALTER TABLE producto
    ADD CONSTRAINT fk_producto_cliente
        FOREIGN KEY (rut_cliente) REFERENCES cliente(rut);

-- Tipos
INSERT INTO tipo (nombre) VALUES
      ('Torta'),
      ('Cupcake');

-- Clientes (RUT ficticios)
INSERT INTO cliente (rut, nombreCompleto, telefono) VALUES
    ('11111111-1', 'Camila Rojas', '912345678'),
    ('22222222-2', 'Matias Gonzalez', '923456789'),
    ('33333333-3', 'Valentina Munoz', '934567890'),
    ('44444444-4', 'Tomas Perez', '945678901'),
    ('55555555-5', 'Antonia Soto', '956789012');