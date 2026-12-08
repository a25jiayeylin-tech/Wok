-- =========================
-- BASE DE DATOS
-- =========================
CREATE DATABASE IF NOT EXISTS wok;
USE wok;

-- =========================
-- TABLA WOK
-- =========================
CREATE TABLE wok (
                     id INT PRIMARY KEY,
                     preu FLOAT NOT NULL,
                     preparat BOOLEAN NOT NULL DEFAULT false
);

-- =========================
-- DATOS DE PRUEBAS
-- =========================

INSERT INTO wok (id,preu, preparat) VALUES
                                        (1, 7.50, false),
                                        (2, 8.20, true),
                                        (3, 9.10, false),
                                        (4, 6.80, true),
                                        (5, 10.00, false);

-- =========================
-- CONSULTAS DE PRUEBA
-- =========================

-- WOKS PENDIENTES (FIFO)
SELECT * FROM wok
WHERE preparat = false
ORDER BY id ASC;

-- WOKS PREPARADOS
SELECT * FROM wok
WHERE preparat = true;

-- TOTAL ORDENADO POR PRECIO
SELECT * FROM wok
ORDER BY preu ASC;

-- PRIMER WOK (FIFO)
SELECT * FROM wok
WHERE preparat = false
ORDER BY id ASC
    LIMIT 1;

-- SIMULAR PREPARAR WOK (UPDATE)
UPDATE wok
SET preparat = true
WHERE id = 1;