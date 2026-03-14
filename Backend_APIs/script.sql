/*Paso 1: Crear la Base de Datos en MySQL
Abre tu phpMyAdmin en el navegador (usualmente yendo a http://localhost/phpmyadmin) y ve a la pestaña SQL. Copia y pega este código para crear tu base de datos y las dos tablas con los campos exactos que configuramos en Android:*/


-- 1. Crear la base de datos
CREATE DATABASE IF NOT EXISTS bd_senati_app;
USE bd_senati_app;

-- 2. Crear la tabla Distrito
CREATE TABLE distrito (
    codigo_distrito VARCHAR(5) PRIMARY KEY,
    nombre_distrito VARCHAR(50) NOT NULL
);

-- 3. Crear la tabla Alumno
CREATE TABLE alumno (
    codigo_alumno VARCHAR(10) PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    apellido VARCHAR(50) NOT NULL,
    numero_dni VARCHAR(8) NOT NULL,
    genero CHAR(1) NOT NULL,
    direccion VARCHAR(100) NOT NULL,
    correo_electronico VARCHAR(100) NOT NULL,
    alumno_codigo_distrito VARCHAR(5) NOT NULL,
    FOREIGN KEY (alumno_codigo_distrito) REFERENCES distrito(codigo_distrito)
);

-- 4. Insertar un par de distritos de prueba para que el Spinner no esté vacío
INSERT INTO distrito (codigo_distrito, nombre_distrito) VALUES 
('D01', 'Comas'),
('D02', 'Los Olivos'),
('D03', 'San Martín de Porres');

