package com.sistemahospitalario.beans;

import com.sistemahospitalario.data.Doctor;
import com.sistemahospitalario.data.Especialidad;
import com.sistemahospitalario.services.DoctorService;
import com.sistemahospitalario.services.EspecialidadService;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.sql.SQLException;
import java.util.List;

@Named
@SessionScoped
public class DoctorBean implements Serializable {
    private static final long serialVersionUID = 1L;

    private Doctor doctor = new Doctor();
    private List<Doctor> doctores;
    private List<Especialidad> especialidades;
    private String mensaje;
    private String tipoMensaje;
    private final DoctorService doctorService = new DoctorService();
    private final EspecialidadService especialidadService = new EspecialidadService();

    public DoctorBean() {
        cargarDatos();
    }

    public void cargarDatos() {
        cargarDoctores();
        cargarEspecialidades();
    }

    public void cargarDoctores() {
        try {
            doctores = doctorService.listarTodos();
        } catch (SQLException e) {
            mensaje = "Error al cargar doctores";
            tipoMensaje = "error";
            System.err.println("Error: " + e.getMessage());
        }
    }

    public void cargarEspecialidades() {
        try {
            especialidades = especialidadService.listarTodas();
        } catch (SQLException e) {
            System.err.println("Error al cargar especialidades: " + e.getMessage());
        }
    }

    public void prepararNuevoDoctor() {
        doctor = new Doctor();
        doctor.setActivo(true);
    }

    public void prepararEdicionDoctor(Doctor d) {
        try {
            doctor = doctorService.obtenerDoctorPorId(d.getId());
            if (doctor == null) {
                doctor = new Doctor();
            }
        } catch (SQLException e) {
            mensaje = "Error al cargar doctor";
            tipoMensaje = "error";
            System.err.println("Error: " + e.getMessage());
        }
    }

    public void guardarDoctor() {
        try {
            if (!validarDoctor()) {
                tipoMensaje = "warn";
                return;
            }

            if (doctor.getId() == null) {
                doctor.setActivo(true);
                doctorService.crearDoctor(doctor);
                mensaje = "Doctor registrado exitosamente";
            } else {
                doctorService.actualizarDoctor(doctor);
                mensaje = "Doctor actualizado exitosamente";
            }
            tipoMensaje = "success";
            cargarDoctores();
            doctor = new Doctor();
        } catch (SQLException e) {
            mensaje = "Error al guardar doctor";
            tipoMensaje = "error";
            System.err.println("Error: " + e.getMessage());
        }
    }

    public void desactivarDoctor(Doctor d) {
        try {
            doctorService.desactivarDoctor(d.getId());
            mensaje = "Doctor desactivado exitosamente";
            tipoMensaje = "success";
            cargarDoctores();
        } catch (SQLException e) {
            mensaje = "Error al desactivar doctor";
            tipoMensaje = "error";
            System.err.println("Error: " + e.getMessage());
        }
    }

    private boolean validarDoctor() {
        if (doctor.getNombre() == null || doctor.getNombre().isEmpty()) {
            mensaje = "El nombre es requerido";
            return false;
        }
        if (doctor.getApellido() == null || doctor.getApellido().isEmpty()) {
            mensaje = "El apellido es requerido";
            return false;
        }
        if (doctor.getIdentidad() == null || doctor.getIdentidad().isEmpty()) {
            mensaje = "La identidad es requerida";
            return false;
        }
        if (doctor.getIdEspecialidad() == null) {
            mensaje = "La especialidad es requerida";
            return false;
        }
        return true;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public List<Doctor> getDoctores() {
        return doctores;
    }

    public void setDoctores(List<Doctor> doctores) {
        this.doctores = doctores;
    }

    public List<Especialidad> getEspecialidades() {
        return especialidades;
    }

    public void setEspecialidades(List<Especialidad> especialidades) {
        this.especialidades = especialidades;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public String getTipoMensaje() {
        return tipoMensaje;
    }

    public void setTipoMensaje(String tipoMensaje) {
        this.tipoMensaje = tipoMensaje;
    }
}

