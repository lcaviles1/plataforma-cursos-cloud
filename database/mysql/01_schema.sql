CREATE DATABASE IF NOT EXISTS plataforma_cursos
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE plataforma_cursos;

CREATE TABLE IF NOT EXISTS cursos (
    id BIGINT NOT NULL AUTO_INCREMENT,
    titulo VARCHAR(120) NOT NULL,
    descripcion VARCHAR(500) NOT NULL,
    instructor_id VARCHAR(100) NOT NULL,
    publicado TINYINT(1) NOT NULL DEFAULT 0,
    fecha_creacion DATETIME(6) NOT NULL,
    PRIMARY KEY (id),
    INDEX idx_cursos_instructor (instructor_id),
    INDEX idx_cursos_publicado (publicado)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS contenidos (
    id BIGINT NOT NULL AUTO_INCREMENT,
    curso_id BIGINT NOT NULL,
    titulo VARCHAR(150) NOT NULL,
    archivo_url VARCHAR(600) NOT NULL,
    fecha_creacion DATETIME(6) NOT NULL,
    PRIMARY KEY (id),
    INDEX idx_contenidos_curso (curso_id),
    CONSTRAINT fk_contenidos_curso
        FOREIGN KEY (curso_id)
        REFERENCES cursos(id)
        ON UPDATE CASCADE
        ON DELETE CASCADE
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS inscripciones (
    id BIGINT NOT NULL AUTO_INCREMENT,
    estudiante_id VARCHAR(100) NOT NULL,
    curso_id BIGINT NOT NULL,
    estado VARCHAR(30) NOT NULL,
    fecha_inscripcion DATETIME(6) NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_inscripcion_estudiante_curso
        UNIQUE (estudiante_id, curso_id),
    INDEX idx_inscripciones_estudiante (estudiante_id),
    INDEX idx_inscripciones_curso (curso_id),
    CONSTRAINT fk_inscripciones_curso
        FOREIGN KEY (curso_id)
        REFERENCES cursos(id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS examenes (
    id BIGINT NOT NULL AUTO_INCREMENT,
    curso_id BIGINT NOT NULL,
    titulo VARCHAR(150) NOT NULL,
    pregunta VARCHAR(1000) NOT NULL,
    puntaje_maximo DECIMAL(10,2) NOT NULL,
    publicado TINYINT(1) NOT NULL DEFAULT 0,
    fecha_creacion DATETIME(6) NOT NULL,
    PRIMARY KEY (id),
    INDEX idx_examenes_curso (curso_id),
    INDEX idx_examenes_publicado (publicado),
    CONSTRAINT fk_examenes_curso
        FOREIGN KEY (curso_id)
        REFERENCES cursos(id)
        ON UPDATE CASCADE
        ON DELETE CASCADE
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS entregas_examen (
    id BIGINT NOT NULL AUTO_INCREMENT,
    examen_id BIGINT NOT NULL,
    estudiante_id VARCHAR(100) NOT NULL,
    respuesta VARCHAR(3000) NOT NULL,
    calificacion DECIMAL(10,2) NULL,
    retroalimentacion VARCHAR(1000) NULL,
    estado VARCHAR(30) NOT NULL,
    fecha_entrega DATETIME(6) NOT NULL,
    fecha_calificacion DATETIME(6) NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_entrega_estudiante_examen
        UNIQUE (estudiante_id, examen_id),
    INDEX idx_entregas_examen (examen_id),
    INDEX idx_entregas_estudiante (estudiante_id),
    CONSTRAINT fk_entregas_examen
        FOREIGN KEY (examen_id)
        REFERENCES examenes(id)
        ON UPDATE CASCADE
        ON DELETE CASCADE
) ENGINE=InnoDB;
