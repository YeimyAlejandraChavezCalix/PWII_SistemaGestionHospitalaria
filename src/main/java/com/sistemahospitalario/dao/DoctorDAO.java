package com.sistemahospitalario.dao;

import com.sistemahospitalario.data.Doctor;
import com.sistemahospitalario.database.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DoctorDAO {

    public int insertar(Doctor doctor) throws SQLException {
        String sql = "INSERT INTO doctores (nombre, apellido, identidad, telefono, correo, id_especialidad, activo) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, doctor.getNombre());
            pstmt.setString(2, doctor.getApellido());
            pstmt.setString(3, doctor.getIdentidad());
            pstmt.setString(4, doctor.getTelefono());
            pstmt.setString(5, doctor.getCorreo());
            pstmt.setInt(6, doctor.getIdEspecialidad());
            pstmt.setInt(7, doctor.getActivo() ? 1 : 0);

            pstmt.executeUpdate();
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    return generatedKeys.getInt(1);
                }
            }
        }
        return -1;
    }

    public void actualizar(Doctor doctor) throws SQLException {
        String sql = "UPDATE doctores SET nombre = ?, apellido = ?, identidad = ?, telefono = ?, correo = ?, " +
                    "id_especialidad = ?, activo = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, doctor.getNombre());
            pstmt.setString(2, doctor.getApellido());
            pstmt.setString(3, doctor.getIdentidad());
            pstmt.setString(4, doctor.getTelefono());
            pstmt.setString(5, doctor.getCorreo());
            pstmt.setInt(6, doctor.getIdEspecialidad());
            pstmt.setInt(7, doctor.getActivo() ? 1 : 0);
            pstmt.setInt(8, doctor.getId());

            pstmt.executeUpdate();
        }
    }

    public void desactivar(int id) throws SQLException {
        String sql = "UPDATE doctores SET activo = 0 WHERE id = ?";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }

    public Doctor buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM doctores WHERE id = ?";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapearResultsetADoctor(rs);
                }
            }
        }
        return null;
    }

    public List<Doctor> listarTodos() throws SQLException {
        List<Doctor> doctores = new ArrayList<>();
        String sql = "SELECT * FROM doctores WHERE activo = 1";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                doctores.add(mapearResultsetADoctor(rs));
            }
        }
        return doctores;
    }

    public List<Doctor> listarPorEspecialidad(int idEspecialidad) throws SQLException {
        List<Doctor> doctores = new ArrayList<>();
        String sql = "SELECT * FROM doctores WHERE id_especialidad = ? AND activo = 1";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idEspecialidad);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    doctores.add(mapearResultsetADoctor(rs));
                }
            }
        }
        return doctores;
    }

    public int contarTodos() throws SQLException {
        String sql = "SELECT COUNT(*) as total FROM doctores WHERE activo = 1";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt("total");
            }
        }
        return 0;
    }

    private Doctor mapearResultsetADoctor(ResultSet rs) throws SQLException {
        Doctor doctor = new Doctor();
        doctor.setId(rs.getInt("id"));
        doctor.setNombre(rs.getString("nombre"));
        doctor.setApellido(rs.getString("apellido"));
        doctor.setIdentidad(rs.getString("identidad"));
        doctor.setTelefono(rs.getString("telefono"));
        doctor.setCorreo(rs.getString("correo"));
        doctor.setIdEspecialidad(rs.getInt("id_especialidad"));
        doctor.setActivo(rs.getInt("activo") == 1);
        return doctor;
    }
}

