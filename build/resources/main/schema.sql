
-- Script de creación de tabla (ejecutar manualmente en PostgreSQL)
CREATE TABLE IF NOT EXISTS usuarios (
    id SERIAL PRIMARY KEY,
    nombres VARCHAR(120) NOT NULL,
    apellidos VARCHAR(120) NOT NULL,
    fecha_nacimiento DATE,
    direccion VARCHAR(200),
    telefono VARCHAR(40),
    correo_electronico VARCHAR(160) UNIQUE NOT NULL,
    salario_base NUMERIC(15,2) NOT NULL
);
