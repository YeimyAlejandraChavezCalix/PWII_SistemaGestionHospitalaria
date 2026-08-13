package com.sistemahospitalario.database;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseInitializer {

    public static synchronized void initialize() {
        try (Connection conn = DatabaseConnection.getInstance().getConnection()) {
            if (conn == null) {
                System.err.println("Failed to establish database connection");
                return;
            }

            try (Statement stmt = conn.createStatement()) {
                // Crear tabla roles
                stmt.execute(
                    "CREATE TABLE IF NOT EXISTS roles (" +
                    "  id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "  nombre VARCHAR(50) NOT NULL UNIQUE" +
                    ")"
                );

                // Crear tabla usuarios
                stmt.execute(
                    "CREATE TABLE IF NOT EXISTS usuarios (" +
                    "  id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "  nombre VARCHAR(100) NOT NULL," +
                    "  usuario VARCHAR(50) NOT NULL UNIQUE," +
                    "  correo VARCHAR(100)," +
                    "  password VARCHAR(255) NOT NULL," +
                    "  id_rol INTEGER NOT NULL," +
                    "  activo INTEGER DEFAULT 1," +
                    "  FOREIGN KEY (id_rol) REFERENCES roles(id)" +
                    ")"
                );

                // Crear tabla especialidades
                stmt.execute(
                    "CREATE TABLE IF NOT EXISTS especialidades (" +
                    "  id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "  nombre VARCHAR(100) NOT NULL UNIQUE," +
                    "  descripcion TEXT," +
                    "  activo INTEGER DEFAULT 1" +
                    ")"
                );

                // Crear tabla pacientes
                stmt.execute(
                    "CREATE TABLE IF NOT EXISTS pacientes (" +
                    "  id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "  nombre VARCHAR(100) NOT NULL," +
                    "  apellido VARCHAR(100) NOT NULL," +
                    "  identidad VARCHAR(20) NOT NULL UNIQUE," +
                    "  fecha_nacimiento DATE," +
                    "  sexo VARCHAR(1)," +
                    "  telefono VARCHAR(20)," +
                    "  correo VARCHAR(100)," +
                    "  direccion TEXT," +
                    "  activo INTEGER DEFAULT 1" +
                    ")"
                );

                // Crear tabla doctores
                stmt.execute(
                    "CREATE TABLE IF NOT EXISTS doctores (" +
                    "  id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "  nombre VARCHAR(100) NOT NULL," +
                    "  apellido VARCHAR(100) NOT NULL," +
                    "  identidad VARCHAR(20) NOT NULL UNIQUE," +
                    "  telefono VARCHAR(20)," +
                    "  correo VARCHAR(100)," +
                    "  id_especialidad INTEGER NOT NULL," +
                    "  activo INTEGER DEFAULT 1," +
                    "  FOREIGN KEY (id_especialidad) REFERENCES especialidades(id)" +
                    ")"
                );

                // Crear tabla citas
                stmt.execute(
                    "CREATE TABLE IF NOT EXISTS citas (" +
                    "  id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "  id_paciente INTEGER NOT NULL," +
                    "  id_doctor INTEGER NOT NULL," +
                    "  fecha DATE NOT NULL," +
                    "  hora TIME NOT NULL," +
                    "  motivo TEXT," +
                    "  estado VARCHAR(20)," +
                    "  activo INTEGER DEFAULT 1," +
                    "  FOREIGN KEY (id_paciente) REFERENCES pacientes(id)," +
                    "  FOREIGN KEY (id_doctor) REFERENCES doctores(id)" +
                    ")"
                );

                // Crear tabla consultas
                stmt.execute(
                    "CREATE TABLE IF NOT EXISTS consultas (" +
                    "  id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "  id_cita INTEGER NOT NULL UNIQUE," +
                    "  diagnostico TEXT," +
                    "  tratamiento TEXT," +
                    "  observaciones TEXT," +
                    "  fecha_consulta DATETIME," +
                    "  activo INTEGER DEFAULT 1," +
                    "  FOREIGN KEY (id_cita) REFERENCES citas(id)" +
                    ")"
                );

                System.out.println("Database tables created successfully");
            }

            // Insertar roles iniciales si no existen
            insertInitialRoles(conn);

            // Insertar usuario administrador inicial si no existe
            insertAdminUser(conn);

            // Insertar especialidades iniciales
            insertInitialSpecialties(conn);

            System.out.println("Database initialization completed");

        } catch (SQLException e) {
            System.err.println("Database initialization error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void insertInitialRoles(Connection conn) throws SQLException {
        try (Statement stmt = conn.createStatement()) {
            // Verificar si los roles ya existen
            var resultSet = stmt.executeQuery("SELECT COUNT(*) as count FROM roles");
            if (resultSet.next() && resultSet.getInt("count") == 0) {
                stmt.executeUpdate("INSERT INTO roles (nombre) VALUES ('ADMIN')");
                stmt.executeUpdate("INSERT INTO roles (nombre) VALUES ('USUARIO')");
                System.out.println("Initial roles inserted");
            }
        }
    }

    private static void insertAdminUser(Connection conn) throws SQLException {
        try (Statement stmt = conn.createStatement()) {
            // Verificar si el usuario admin ya existe
            var resultSet = stmt.executeQuery("SELECT COUNT(*) as count FROM usuarios WHERE usuario = 'admin'");
            if (resultSet.next() && resultSet.getInt("count") == 0) {
                stmt.executeUpdate(
                    "INSERT INTO usuarios (nombre, usuario, correo, password, id_rol, activo) " +
                    "VALUES ('Administrador', 'admin', 'admin@hospital.com', '123456', 1, 1)"
                );
                System.out.println("Admin user created: usuario='admin', password='123456'");
            }
        }
    }

    private static void insertInitialSpecialties(Connection conn) throws SQLException {
        try (Statement stmt = conn.createStatement()) {
            // Verificar cuántas especialidades existen
            var resultSet = stmt.executeQuery("SELECT COUNT(*) as count FROM especialidades");
            if (resultSet.next() && resultSet.getInt("count") == 0) {
                stmt.executeUpdate(
                    "INSERT INTO especialidades (nombre, descripcion, activo) " +
                    "VALUES ('Medicina General', 'Atención médica general', 1)"
                );
                stmt.executeUpdate(
                    "INSERT INTO especialidades (nombre, descripcion, activo) " +
                    "VALUES ('Pediatría', 'Medicina para niños', 1)"
                );
                stmt.executeUpdate(
                    "INSERT INTO especialidades (nombre, descripcion, activo) " +
                    "VALUES ('Cardiología', 'Enfermedades del corazón', 1)"
                );
                stmt.executeUpdate(
                    "INSERT INTO especialidades (nombre, descripcion, activo) " +
                    "VALUES ('Odontología', 'Cuidado dental', 1)"
                );
                stmt.executeUpdate(
                    "INSERT INTO especialidades (nombre, descripcion, activo) " +
                    "VALUES ('Ginecología', 'Medicina femenina', 1)"
                );
                System.out.println("Initial specialties inserted");
            }
        }
    }
}

