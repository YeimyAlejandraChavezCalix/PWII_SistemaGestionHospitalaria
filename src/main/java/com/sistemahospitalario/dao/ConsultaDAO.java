package com.sistemahospitalario.dao;

import com.sistemahospitalario.data.Consulta;
import com.sistemahospitalario.database.DatabaseConnection;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ConsultaDAO {

    public int insertar(Consulta consulta) throws SQLException {
        String sql = "INSERT INTO consultas (id_cita, diagnostico, tratamiento, observaciones, fecha_consulta, activo) " +
                    "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, consulta.getIdCita());
            pstmt.setString(2, consulta.getDiagnostico());
            pstmt.setString(3, consulta.getTratamiento());
            pstmt.setString(4, consulta.getObservaciones());
            pstmt.setString(5, consulta.getFechaConsulta().toString());
            pstmt.setInt(6, consulta.getActivo() ? 1 : 0);

            pstmt.executeUpdate();
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    return generatedKeys.getInt(1);
                }
            }
        }
        return -1;
    }

    public void actualizar(Consulta consulta) throws SQLException {
        String sql = "UPDATE consultas SET id_cita = ?, diagnostico = ?, tratamiento = ?, observaciones = ?, fecha_consulta = ?, activo = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, consulta.getIdCita());
            pstmt.setString(2, consulta.getDiagnostico());
            pstmt.setString(3, consulta.getTratamiento());
            pstmt.setString(4, consulta.getObservaciones());
            pstmt.setString(5, consulta.getFechaConsulta().toString());
            pstmt.setInt(6, consulta.getActivo() ? 1 : 0);
            pstmt.setInt(7, consulta.getId());

            pstmt.executeUpdate();
        }
    }

    public void desactivar(int id) throws SQLException {
        String sql = "UPDATE consultas SET activo = 0 WHERE id = ?";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }

    public Consulta buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM consultas WHERE id = ?";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapearResultsetAConsulta(rs);
                }
            }
        }
        return null;
    }

    public Consulta buscarPorIdCita(int idCita) throws SQLException {
        String sql = "SELECT * FROM consultas WHERE id_cita = ? AND activo = 1";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idCita);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapearResultsetAConsulta(rs);
                }
            }
        }
        return null;
    }

    public List<Consulta> listarTodos() throws SQLException {
        List<Consulta> consultas = new ArrayList<>();
        String sql = "SELECT * FROM consultas WHERE activo = 1";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                consultas.add(mapearResultsetAConsulta(rs));
            }
        }
        return consultas;
    }

    public int contarTodos() throws SQLException {
        String sql = "SELECT COUNT(*) as total FROM consultas WHERE activo = 1";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt("total");
            }
        }
        return 0;
    }

    private Consulta mapearResultsetAConsulta(ResultSet rs) throws SQLException {
        Consulta consulta = new Consulta();
        consulta.setId(rs.getInt("id"));
        consulta.setIdCita(rs.getInt("id_cita"));
        consulta.setDiagnostico(rs.getString("diagnostico"));
        consulta.setTratamiento(rs.getString("tratamiento"));
        consulta.setObservaciones(rs.getString("observaciones"));
        String fechaConsulta = rs.getString("fecha_consulta");
        if (fechaConsulta != null && !fechaConsulta.isEmpty()) {
            consulta.setFechaConsulta(LocalDateTime.parse(fechaConsulta));
        }
        consulta.setActivo(rs.getInt("activo") == 1);
        return consulta;
    }
}

