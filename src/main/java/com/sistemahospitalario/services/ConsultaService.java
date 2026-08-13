package com.sistemahospitalario.services;

import com.sistemahospitalario.data.Consulta;
import com.sistemahospitalario.dao.CitaDAO;
import com.sistemahospitalario.dao.ConsultaDAO;

import java.sql.SQLException;
import java.util.List;

public class ConsultaService {
    private final ConsultaDAO consultaDAO = new ConsultaDAO();
    private final CitaDAO citaDAO = new CitaDAO();

    public int crearConsulta(Consulta consulta) throws SQLException {
        return consultaDAO.insertar(consulta);
    }

    public void actualizarConsulta(Consulta consulta) throws SQLException {
        consultaDAO.actualizar(consulta);
    }

    public void desactivarConsulta(int id) throws SQLException {
        consultaDAO.desactivar(id);
    }

    public Consulta obtenerConsultaPorId(int id) throws SQLException {
        Consulta consulta = consultaDAO.buscarPorId(id);
        if (consulta != null) {
            consulta.setCita(citaDAO.buscarPorId(consulta.getIdCita()));
        }
        return consulta;
    }

    public Consulta obtenerConsultaPorIdCita(int idCita) throws SQLException {
        Consulta consulta = consultaDAO.buscarPorIdCita(idCita);
        if (consulta != null) {
            consulta.setCita(citaDAO.buscarPorId(consulta.getIdCita()));
        }
        return consulta;
    }

    public List<Consulta> listarTodas() throws SQLException {
        List<Consulta> consultas = consultaDAO.listarTodos();
        for (Consulta consulta : consultas) {
            consulta.setCita(citaDAO.buscarPorId(consulta.getIdCita()));
        }
        return consultas;
    }

    public int contarTotalConsultas() throws SQLException {
        return consultaDAO.contarTodos();
    }
}

