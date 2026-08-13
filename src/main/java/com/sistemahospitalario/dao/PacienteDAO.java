package com.sistemahospitalario.dao;

import com.sistemahospitalario.data.Paciente;
import com.sistemahospitalario.database.DatabaseConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PacienteDAO {

    public int insertar(Paciente paciente) throws SQLException {
        String sql = "INSERT INTO pacientes (nombre, apellido, identidad, fecha_nacimiento, sexo, telefono, correo, direccion, activo) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, paciente.getNombre());
            pstmt.setString(2, paciente.getApellido());
            pstmt.setString(3, paciente.getIdentidad());
            pstmt.setString(4, paciente.getFechaNacimiento().toString());
            pstmt.setString(5, paciente.getSexo());
            pstmt.setString(6, paciente.getTelefono());
            pstmt.setString(7, paciente.getCorreo());
            pstmt.setString(8, paciente.getDireccion());
            pstmt.setInt(9, paciente.getActivo() ? 1 : 0);

            pstmt.executeUpdate();
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    return generatedKeys.getInt(1);
                }
            }
        }
        return -1;
    }

    public void actualizar(Paciente paciente) throws SQLException {
        String sql = "UPDATE pacientes SET nombre = ?, apellido = ?, identidad = ?, fecha_nacimiento = ?, sexo = ?, " +
                    "telefono = ?, correo = ?, direccion = ?, activo = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, paciente.getNombre());
            pstmt.setString(2, paciente.getApellido());
            pstmt.setString(3, paciente.getIdentidad());
            pstmt.setString(4, paciente.getFechaNacimiento().toString());
            pstmt.setString(5, paciente.getSexo());
            pstmt.setString(6, paciente.getTelefono());
            pstmt.setString(7, paciente.getCorreo());
            pstmt.setString(8, paciente.getDireccion());
            pstmt.setInt(9, paciente.getActivo() ? 1 : 0);
            pstmt.setInt(10, paciente.getId());

            pstmt.executeUpdate();
        }
    }

    public void desactivar(int id) throws SQLException {
        String sql = "UPDATE pacientes SET activo = 0 WHERE id = ?";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }

    public Paciente buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM pacientes WHERE id = ?";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapearResultsetAPaciente(rs);
                }
            }
        }
        return null;
    }

    public List<Paciente> listarTodos() throws SQLException {
        List<Paciente> pacientes = new ArrayList<>();
        String sql = "SELECT * FROM pacientes WHERE activo = 1";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                pacientes.add(mapearResultsetAPaciente(rs));
            }
        }
        return pacientes;
    }

    public int contarTodos() throws SQLException {
        String sql = "SELECT COUNT(*) as total FROM pacientes WHERE activo = 1";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt("total");
            }
        }
        return 0;
    }

    private Paciente mapearResultsetAPaciente(ResultSet rs) throws SQLException {
        Paciente paciente = new Paciente();
        paciente.setId(rs.getInt("id"));
        paciente.setNombre(rs.getString("nombre"));
        paciente.setApellido(rs.getString("apellido"));
        paciente.setIdentidad(rs.getString("identidad"));
        String fechaNac = rs.getString("fecha_nacimiento");
        if (fechaNac != null && !fechaNac.isEmpty()) {
            paciente.setFechaNacimiento(LocalDate.parse(fechaNac));
        }
        paciente.setSexo(rs.getString("sexo"));
        paciente.setTelefono(rs.getString("telefono"));
        paciente.setCorreo(rs.getString("correo"));
        paciente.setDireccion(rs.getString("direccion"));
        paciente.setActivo(rs.getInt("activo") == 1);
        return paciente;
    }
}

