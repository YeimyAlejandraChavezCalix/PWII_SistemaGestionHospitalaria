package com.sistemahospitalario.services;

import com.sistemahospitalario.data.Doctor;
import com.sistemahospitalario.dao.DoctorDAO;
import com.sistemahospitalario.dao.EspecialidadDAO;

import java.sql.SQLException;
import java.util.List;

public class DoctorService {
    private final DoctorDAO doctorDAO = new DoctorDAO();
    private final EspecialidadDAO especialidadDAO = new EspecialidadDAO();

    public int crearDoctor(Doctor doctor) throws SQLException {
        return doctorDAO.insertar(doctor);
    }

    public void actualizarDoctor(Doctor doctor) throws SQLException {
        doctorDAO.actualizar(doctor);
    }

    public void desactivarDoctor(int id) throws SQLException {
        doctorDAO.desactivar(id);
    }

    public Doctor obtenerDoctorPorId(int id) throws SQLException {
        Doctor doctor = doctorDAO.buscarPorId(id);
        if (doctor != null && doctor.getIdEspecialidad() != null) {
            doctor.setEspecialidad(especialidadDAO.buscarPorId(doctor.getIdEspecialidad()));
        }
        return doctor;
    }

    public List<Doctor> listarTodos() throws SQLException {
        List<Doctor> doctores = doctorDAO.listarTodos();
        for (Doctor doctor : doctores) {
            if (doctor.getIdEspecialidad() != null) {
                doctor.setEspecialidad(especialidadDAO.buscarPorId(doctor.getIdEspecialidad()));
            }
        }
        return doctores;
    }

    public int contarTotalDoctores() throws SQLException {
        return doctorDAO.contarTodos();
    }
}

