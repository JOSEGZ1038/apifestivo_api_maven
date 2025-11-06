CREATE DATABASE "Festivos";

CREATE TABLE pais (
    id SERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE tipo_festivo (
    id SERIAL PRIMARY KEY,
    tipo VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE festivo (
    id SERIAL PRIMARY KEY,
    nombre VARCHAR(200) NOT NULL,
    dia INTEGER NOT NULL CHECK (dia >= 1 AND dia <= 31),
    mes INTEGER NOT NULL CHECK (mes >= 1 AND mes <= 12),
    dias_pascua INTEGER,
    pais_id INTEGER NOT NULL,
    tipo_id INTEGER NOT NULL,
    CONSTRAINT fk_pais FOREIGN KEY (pais_id) REFERENCES pais(id) ON DELETE CASCADE,
    CONSTRAINT fk_tipo FOREIGN KEY (tipo_id) REFERENCES tipo_festivo(id) ON DELETE CASCADE
);

CREATE INDEX idx_festivo_pais ON festivo(pais_id);
CREATE INDEX idx_festivo_tipo ON festivo(tipo_id);
CREATE INDEX idx_festivo_fecha ON festivo(mes, dia);

INSERT INTO pais (nombre) VALUES ('Colombia');
INSERT INTO pais (nombre) VALUES ('México');
INSERT INTO pais (nombre) VALUES ('Argentina');

INSERT INTO tipo_festivo (tipo) VALUES ('Fijo');
INSERT INTO tipo_festivo (tipo) VALUES ('Ley Emiliani');
INSERT INTO tipo_festivo (tipo) VALUES ('Pascua');
INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Año Nuevo', 1, 1, NULL, 1, 1);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Día de los Reyes Magos', 6, 1, NULL, 1, 2);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Día de San José', 19, 3, NULL, 1, 2);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Jueves Santo', 1, 1, -3, 1, 3);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Viernes Santo', 1, 1, -2, 1, 3);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Domingo de Resurrección', 1, 1, 0, 1, 3);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Día del Trabajo', 1, 5, NULL, 1, 1);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Ascensión del Señor', 1, 1, 43, 1, 3);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Corpus Christi', 1, 1, 64, 1, 3);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Sagrado Corazón de Jesús', 1, 1, 71, 1, 3);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('San Pedro y San Pablo', 29, 6, NULL, 1, 2);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Día de la Independencia', 20, 7, NULL, 1, 1);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Batalla de Boyacá', 7, 8, NULL, 1, 1);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Asunción de la Virgen', 15, 8, NULL, 1, 2);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Día de la Raza', 12, 10, NULL, 1, 2);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Todos los Santos', 1, 11, NULL, 1, 2);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Independencia de Cartagena', 11, 11, NULL, 1, 2);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Inmaculada Concepción', 8, 12, NULL, 1, 1);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Navidad', 25, 12, NULL, 1, 1);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Año Nuevo', 1, 1, NULL, 2, 1);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Día de la Constitución', 5, 2, NULL, 2, 1);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Natalicio de Benito Juárez', 21, 3, NULL, 2, 1);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Jueves Santo', 1, 1, -3, 2, 3);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Viernes Santo', 1, 1, -2, 2, 3);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Día del Trabajo', 1, 5, NULL, 2, 1);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Día de la Independencia', 16, 9, NULL, 2, 1);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Día de la Revolución', 20, 11, NULL, 2, 1);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Transmisión del Poder Ejecutivo Federal', 1, 10, NULL, 2, 1);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Día de Muertos', 2, 11, NULL, 2, 1);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Día de la Virgen de Guadalupe', 12, 12, NULL, 2, 1);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Navidad', 25, 12, NULL, 2, 1);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Año Nuevo', 1, 1, NULL, 3, 1);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Carnaval (Lunes)', 1, 1, -48, 3, 3);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Carnaval (Martes)', 1, 1, -47, 3, 3);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Día Nacional de la Memoria por la Verdad y la Justicia', 24, 3, NULL, 3, 1);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Viernes Santo', 1, 1, -2, 3, 3);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Día del Veterano y de los Caídos en la Guerra de Malvinas', 2, 4, NULL, 3, 1);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Día del Trabajador', 1, 5, NULL, 3, 1);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Revolución de Mayo', 25, 5, NULL, 3, 1);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Paso a la Inmortalidad del Gral. Manuel Belgrano', 20, 6, NULL, 3, 1);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Día de la Independencia', 9, 7, NULL, 3, 1);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Paso a la Inmortalidad del Gral. José de San Martín', 17, 8, NULL, 3, 1);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Día del Respeto a la Diversidad Cultural', 12, 10, NULL, 3, 1);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Día de la Soberanía Nacional', 20, 11, NULL, 3, 1);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Inmaculada Concepción de María', 8, 12, NULL, 3, 1);

INSERT INTO festivo (nombre, dia, mes, dias_pascua, pais_id, tipo_id) 
VALUES ('Navidad', 25, 12, NULL, 3, 1);

SELECT * FROM pais;
SELECT * FROM tipo_festivo;
SELECT f.nombre, f.dia, f.mes, f.dias_pascua, p.nombre as pais, t.tipo as tipo_festivo
FROM festivo f
JOIN pais p ON f.pais_id = p.id
JOIN tipo_festivo t ON f.tipo_id = t.id
ORDER BY f.mes, f.dia;