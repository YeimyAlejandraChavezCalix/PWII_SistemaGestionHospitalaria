package com.sistemahospitalario.services;

import com.sistemahospitalario.data.Cita;
import com.sistemahospitalario.dao.CitaDAO;
import com.sistemahospitalario.dao.DoctorDAO;
import com.sistemahospitalario.dao.PacienteDAO;

import java.sql.SQLException;
import java.util.List;

public class CitaService {
    private final CitaDAO citaDAO = new CitaDAO();
    private final PacienteDAO pacienteDAO = new PacienteDAO();
    private final DoctorDAO doctorDAO = new DoctorDAO();

    public int crearCita(Cita cita) throws SQLException {
        if (cita.getEstado() == null || cita.getEstado().isEmpty()) {
            cita.setEstado("PENDIENTE");
        }
        return citaDAO.insertar(cita);
    }

    public void actualizarCita(Cita cita) throws SQLException {
        citaDAO.actualizar(cita);
    }

    public void desactivarCita(int id) throws SQLException {
        citaDAO.desactivar(id);
    }

    public void cambiarEstadoCita(int id, String estado) throws SQLException {
        citaDAO.cambiarEstado(id, estado);
    }

    public Cita obtenerCitaPorId(int id) throws SQLException {
        Cita cita = citaDAO.buscarPorId(id);
        if (cita != null) {
            cita.setPaciente(pacienteDAO.buscarPorId(cita.getIdPaciente()));
            cita.setDoctor(doctorDAO.buscarPorId(cita.getIdDoctor()));
        }
        return cita;
    }

    public List<Cita> listarTodas() throws SQLException {
        List<Cita> citas = citaDAO.listarTodos();
        for (Cita cita : citas) {
            cita.setPaciente(pacienteDAO.buscarPorId(cita.getIdPaciente()));
            cita.setDoctor(doctorDAO.buscarPorId(cita.getIdDoctor()));
        }
        return citas;
    }

    public int contarTotalCitas() throws SQLException {
        return citaDAO.contarTodos();
    }

    public int contarCitasPorEstado(String estado) throws SQLException {
        return citaDAO.contarPorEstado(estado);
    }
}

