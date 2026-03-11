-- Esquema banco_clientes - Ejecutar: psql -U postgres -d banco_clientes -f BaseDatos_clientes.sql
CREATE TABLE IF NOT EXISTS clientes (
    id BIGSERIAL PRIMARY KEY,
    cliente_id VARCHAR(50) UNIQUE NOT NULL,
    contrasena VARCHAR(255) NOT NULL,
    estado BOOLEAN NOT NULL DEFAULT true,
    nombre VARCHAR(100) NOT NULL,
    genero VARCHAR(20),
    edad INTEGER,
    identificacion VARCHAR(20) UNIQUE NOT NULL,
    direccion VARCHAR(255),
    telefono VARCHAR(20)
);
CREATE INDEX IF NOT EXISTS idx_clientes_cliente_id ON clientes(cliente_id);
