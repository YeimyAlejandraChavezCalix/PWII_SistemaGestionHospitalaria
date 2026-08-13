package com.sistemahospitalario.dao;

import com.sistemahospitalario.data.Especialidad;
import com.sistemahospitalario.database.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EspecialidadDAO {

    public int insertar(Especialidad especialidad) throws SQLException {
        String sql = "INSERT INTO especialidades (nombre, descripcion, activo) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, especialidad.getNombre());
            pstmt.setString(2, especialidad.getDescripcion());
            pstmt.setInt(3, especialidad.getActivo() ? 1 : 0);

            pstmt.executeUpdate();
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    return generatedKeys.getInt(1);
                }
            }
        }
        return -1;
    }

    public void actualizar(Especialidad especialidad) throws SQLException {
        String sql = "UPDATE especialidades SET nombre = ?, descripcion = ?, activo = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, especialidad.getNombre());
            pstmt.setString(2, especialidad.getDescripcion());
            pstmt.setInt(3, especialidad.getActivo() ? 1 : 0);
            pstmt.setInt(4, especialidad.getId());

            pstmt.executeUpdate();
        }
    }

    public void desactivar(int id) throws SQLException {
        String sql = "UPDATE especialidades SET activo = 0 WHERE id = ?";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }

    public Especialidad buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM especialidades WHERE id = ?";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapearResultsetAEspecialidad(rs);
                }
            }
        }
        return null;
    }

    public List<Especialidad> listarTodos() throws SQLException {
        List<Especialidad> especialidades = new ArrayList<>();
        String sql = "SELECT * FROM especialidades WHERE activo = 1";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                especialidades.add(mapearResultsetAEspecialidad(rs));
            }
        }
        return especialidades;
    }

    public List<Especialidad> listarTodosInclusoInactivos() throws SQLException {
        List<Especialidad> especialidades = new ArrayList<>();
        String sql = "SELECT * FROM especialidades";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                especialidades.add(mapearResultsetAEspecialidad(rs));
            }
        }
        return especialidades;
    }

    private Especialidad mapearResultsetAEspecialidad(ResultSet rs) throws SQLException {
        Especialidad especialidad = new Especialidad();
        especialidad.setId(rs.getInt("id"));
        especialidad.setNombre(rs.getString("nombre"));
        especialidad.setDescripcion(rs.getString("descripcion"));
        especialidad.setActivo(rs.getInt("activo") == 1);
        return especialidad;
    }
}

