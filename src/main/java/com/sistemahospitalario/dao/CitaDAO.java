package com.sistemahospitalario.dao;

import com.sistemahospitalario.data.Cita;
import com.sistemahospitalario.database.DatabaseConnection;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class CitaDAO {

    public int insertar(Cita cita) throws SQLException {
        String sql = "INSERT INTO citas (id_paciente, id_doctor, fecha, hora, motivo, estado, activo) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, cita.getIdPaciente());
            pstmt.setInt(2, cita.getIdDoctor());
            pstmt.setString(3, cita.getFecha().toString());
            pstmt.setString(4, cita.getHora().toString());
            pstmt.setString(5, cita.getMotivo());
            pstmt.setString(6, cita.getEstado() != null ? cita.getEstado() : "PENDIENTE");
            pstmt.setInt(7, cita.getActivo() ? 1 : 0);

            pstmt.executeUpdate();
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    return generatedKeys.getInt(1);
                }
            }
        }
        return -1;
    }

    public void actualizar(Cita cita) throws SQLException {
        String sql = "UPDATE citas SET id_paciente = ?, id_doctor = ?, fecha = ?, hora = ?, motivo = ?, estado = ?, activo = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, cita.getIdPaciente());
            pstmt.setInt(2, cita.getIdDoctor());
            pstmt.setString(3, cita.getFecha().toString());
            pstmt.setString(4, cita.getHora().toString());
            pstmt.setString(5, cita.getMotivo());
            pstmt.setString(6, cita.getEstado());
            pstmt.setInt(7, cita.getActivo() ? 1 : 0);
            pstmt.setInt(8, cita.getId());

            pstmt.executeUpdate();
        }
    }

    public void desactivar(int id) throws SQLException {
        String sql = "UPDATE citas SET activo = 0 WHERE id = ?";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }

    public void cambiarEstado(int id, String estado) throws SQLException {
        String sql = "UPDATE citas SET estado = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, estado);
            pstmt.setInt(2, id);
            pstmt.executeUpdate();
        }
    }

    public Cita buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM citas WHERE id = ?";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapearResultsetACita(rs);
                }
            }
        }
        return null;
    }

    public List<Cita> listarTodos() throws SQLException {
        List<Cita> citas = new ArrayList<>();
        String sql = "SELECT * FROM citas WHERE activo = 1";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                citas.add(mapearResultsetACita(rs));
            }
        }
        return citas;
    }

    public int contarTodos() throws SQLException {
        String sql = "SELECT COUNT(*) as total FROM citas WHERE activo = 1";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt("total");
            }
        }
        return 0;
    }

    public int contarPorEstado(String estado) throws SQLException {
        String sql = "SELECT COUNT(*) as total FROM citas WHERE estado = ? AND activo = 1";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, estado);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("total");
                }
            }
        }
        return 0;
    }

    private Cita mapearResultsetACita(ResultSet rs) throws SQLException {
        Cita cita = new Cita();
        cita.setId(rs.getInt("id"));
        cita.setIdPaciente(rs.getInt("id_paciente"));
        cita.setIdDoctor(rs.getInt("id_doctor"));
        String fecha = rs.getString("fecha");
        if (fecha != null && !fecha.isEmpty()) {
            cita.setFecha(LocalDate.parse(fecha));
        }
        String hora = rs.getString("hora");
        if (hora != null && !hora.isEmpty()) {
            cita.setHora(LocalTime.parse(hora));
        }
        cita.setMotivo(rs.getString("motivo"));
        cita.setEstado(rs.getString("estado"));
        cita.setActivo(rs.getInt("activo") == 1);
        return cita;
    }
}

