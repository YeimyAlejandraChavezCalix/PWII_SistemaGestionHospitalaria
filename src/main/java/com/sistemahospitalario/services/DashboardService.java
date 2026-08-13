package com.sistemahospitalario.services;

import com.sistemahospitalario.dao.CitaDAO;
import com.sistemahospitalario.dao.ConsultaDAO;
import com.sistemahospitalario.dao.DoctorDAO;
import com.sistemahospitalario.dao.PacienteDAO;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

public class DashboardService {
    private final PacienteDAO pacienteDAO = new PacienteDAO();
    private final DoctorDAO doctorDAO = new DoctorDAO();
    private final CitaDAO citaDAO = new CitaDAO();
    private final ConsultaDAO consultaDAO = new ConsultaDAO();

    public int getTotalPacientes() throws SQLException {
        return pacienteDAO.contarTodos();
    }

    public int getTotalDoctores() throws SQLException {
        return doctorDAO.contarTodos();
    }

    public int getTotalCitas() throws SQLException {
        return citaDAO.contarTodos();
    }

    public int getTotalConsultas() throws SQLException {
        return consultaDAO.contarTodos();
    }

    public int getCitasPendientes() throws SQLException {
        return citaDAO.contarPorEstado("PENDIENTE");
    }

    public Map<String, Integer> getEstadisticasCitasPorEstado() throws SQLException {
        Map<String, Integer> estadisticas = new HashMap<>();
        estadisticas.put("PENDIENTE", citaDAO.contarPorEstado("PENDIENTE"));
        estadisticas.put("CONFIRMADA", citaDAO.contarPorEstado("CONFIRMADA"));
        estadisticas.put("ATENDIDA", citaDAO.contarPorEstado("ATENDIDA"));
        estadisticas.put("CANCELADA", citaDAO.contarPorEstado("CANCELADA"));
        return estadisticas;
    }
}

