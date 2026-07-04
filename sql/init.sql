CREATE DATABASE IF NOT EXISTS recruitai_usuarios;
CREATE DATABASE IF NOT EXISTS recruitai_vacantes;
CREATE DATABASE IF NOT EXISTS recruitai_evaluaciones;

USE recruitai_usuarios;
CREATE TABLE IF NOT EXISTS usuarios (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    rol VARCHAR(50) NOT NULL,
    fecha_registro DATETIME NOT NULL
);

INSERT INTO usuarios (nombre, email, password, rol, fecha_registro)
VALUES ('Ana Pérez', 'ana@recruitai.com', '123456', 'CANDIDATO', NOW())
ON DUPLICATE KEY UPDATE email=email;

USE recruitai_vacantes;
CREATE TABLE IF NOT EXISTS vacantes (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    titulo VARCHAR(150) NOT NULL,
    descripcion TEXT NOT NULL,
    empresa VARCHAR(100) NOT NULL,
    ubicacion VARCHAR(100) NOT NULL,
    fecha_creacion DATETIME NOT NULL
);

CREATE TABLE IF NOT EXISTS postulaciones (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    usuario_id BIGINT NOT NULL,
    vacante_id BIGINT NOT NULL,
    estado VARCHAR(50) NOT NULL,
    fecha_postulacion DATETIME NOT NULL
);

INSERT INTO vacantes (titulo, descripcion, empresa, ubicacion, fecha_creacion)
VALUES ('Desarrollador Java', 'Vacante junior para backend', 'RecruitAI', 'Lima', NOW());

USE recruitai_evaluaciones;
CREATE TABLE IF NOT EXISTS evaluaciones (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    usuario_id BIGINT NOT NULL,
    vacante_id BIGINT NOT NULL,
    puntaje INT NOT NULL,
    observacion VARCHAR(255) NOT NULL,
    fecha DATETIME NOT NULL
);
