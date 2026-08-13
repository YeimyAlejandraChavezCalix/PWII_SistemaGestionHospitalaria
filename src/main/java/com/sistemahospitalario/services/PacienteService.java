package com.sistemahospitalario.services;

import com.sistemahospitalario.data.Paciente;
import com.sistemahospitalario.dao.PacienteDAO;

import java.sql.SQLException;
import java.util.List;

public class PacienteService {
    private final PacienteDAO pacienteDAO = new PacienteDAO();

    public int crearPaciente(Paciente paciente) throws SQLException {
        return pacienteDAO.insertar(paciente);
    }

    public void actualizarPaciente(Paciente paciente) throws SQLException {
        pacienteDAO.actualizar(paciente);
    }

    public void desactivarPaciente(int id) throws SQLException {
        pacienteDAO.desactivar(id);
    }

    public Paciente obtenerPacientePorId(int id) throws SQLException {
        return pacienteDAO.buscarPorId(id);
    }

    public List<Paciente> listarTodos() throws SQLException {
        return pacienteDAO.listarTodos();
    }

    public int contarTotalPacientes() throws SQLException {
        return pacienteDAO.contarTodos();
    }
}

