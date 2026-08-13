package com.sistemahospitalario.services;

import com.sistemahospitalario.data.Especialidad;
import com.sistemahospitalario.dao.EspecialidadDAO;

import java.sql.SQLException;
import java.util.List;

public class EspecialidadService {
    private final EspecialidadDAO especialidadDAO = new EspecialidadDAO();

    public int crearEspecialidad(Especialidad especialidad) throws SQLException {
        return especialidadDAO.insertar(especialidad);
    }

    public void actualizarEspecialidad(Especialidad especialidad) throws SQLException {
        especialidadDAO.actualizar(especialidad);
    }

    public void desactivarEspecialidad(int id) throws SQLException {
        especialidadDAO.desactivar(id);
    }

    public Especialidad obtenerEspecialidadPorId(int id) throws SQLException {
        return especialidadDAO.buscarPorId(id);
    }

    public List<Especialidad> listarTodas() throws SQLException {
        return especialidadDAO.listarTodos();
    }

    public List<Especialidad> listarTodasInclusoInactivas() throws SQLException {
        return especialidadDAO.listarTodosInclusoInactivos();
    }
}

