/* ============================================
   CREACIÓN DE BASE DE DATOS
   ============================================ */
CREATE DATABASE IF NOT EXISTS seguridad_db
CHARACTER SET utf8mb4
COLLATE utf8mb4_general_ci;

USE seguridad_db;

/* ============================================
   TABLA: curso
   ============================================ */
CREATE TABLE curso (
    id INT AUTO_INCREMENT PRIMARY KEY,
    vchCurNombre VARCHAR(100) NOT NULL,
    intCurCreditos INT NOT NULL
);

/* ============================================
   TABLA: users
   ============================================ */
CREATE TABLE users (
    username VARCHAR(50) NOT NULL PRIMARY KEY,
    password VARCHAR(100) NOT NULL,
    enabled BOOLEAN NOT NULL
);

/* ============================================
   TABLA: authorities
   ============================================ */
CREATE TABLE authorities (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL,
    authority VARCHAR(50) NOT NULL,
    CONSTRAINT fk_authorities_users
        FOREIGN KEY (username)
        REFERENCES users(username)
        ON DELETE CASCADE
);

/* ============================================
   DATOS INICIALES
   ============================================ */

/* === CURSOS === */
INSERT INTO curso (vchCurNombre, intCurCreditos) VALUES ('Programmer', 5);
INSERT INTO curso (vchCurNombre, intCurCreditos) VALUES ('Developer', 5);
INSERT INTO curso (vchCurNombre, intCurCreditos) VALUES ('Expert', 3);

/* === USUARIOS (Contraseñas encriptadas con BCrypt) === */
/* Password real: 123456 */

INSERT INTO users (username, password, enabled)
VALUES ('rcolle', '$2a$10$qZf1RwpZbAVxAKa6w8jIP0DRBqPhWkZCIxB/eYhaFmK8Hb5PsfSmK', 1);

INSERT INTO users (username, password, enabled)
VALUES ('admin', '$2a$10$FgfC08u0mn1.fowFMjYD.ZVLDhIVOAXxM2vW1l3Ve3Xcc5QhV3qG2', 1);

/* === ROLES === */
INSERT INTO authorities (username, authority) VALUES ('rcolle', 'ROLE_USER');
INSERT INTO authorities (username, authority) VALUES ('admin', 'ROLE_ADMIN');
INSERT INTO authorities (username, authority) VALUES ('admin', 'ROLE_USER');
