package com.sistemahospitalario.beans;

import com.sistemahospitalario.data.Paciente;
import com.sistemahospitalario.services.PacienteService;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import jakarta.faces.context.FacesContext;

import java.io.Serializable;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

@Named
@SessionScoped
public class PacienteBean implements Serializable {
    private static final long serialVersionUID = 1L;

    private Paciente paciente = new Paciente();
    private List<Paciente> pacientes;
    private String mensaje;
    private String tipoMensaje;
    private final PacienteService pacienteService = new PacienteService();

    public PacienteBean() {
        cargarPacientes();
    }

    public void cargarPacientes() {
        try {
            pacientes = pacienteService.listarTodos();
        } catch (SQLException e) {
            mensaje = "Error al cargar pacientes";
            tipoMensaje = "error";
            System.err.println("Error: " + e.getMessage());
        }
    }

    public void prepararNuevoPaciente() {
        paciente = new Paciente();
        paciente.setActivo(true);
    }

    public void prepararEdicionPaciente(Paciente p) {
        try {
            paciente = pacienteService.obtenerPacientePorId(p.getId());
            if (paciente == null) {
                paciente = new Paciente();
            }
        } catch (SQLException e) {
            mensaje = "Error al cargar paciente";
            tipoMensaje = "error";
            System.err.println("Error: " + e.getMessage());
        }
    }

    public void guardarPaciente() {
        try {
            if (!validarPaciente()) {
                tipoMensaje = "warn";
                return;
            }

            if (paciente.getId() == null) {
                paciente.setActivo(true);
                pacienteService.crearPaciente(paciente);
                mensaje = "Paciente creado exitosamente";
            } else {
                pacienteService.actualizarPaciente(paciente);
                mensaje = "Paciente actualizado exitosamente";
            }
            tipoMensaje = "success";
            cargarPacientes();
            paciente = new Paciente();
        } catch (SQLException e) {
            mensaje = "Error al guardar paciente";
            tipoMensaje = "error";
            System.err.println("Error: " + e.getMessage());
        }
    }

    public void desactivarPaciente(Paciente p) {
        try {
            pacienteService.desactivarPaciente(p.getId());
            mensaje = "Paciente desactivado exitosamente";
            tipoMensaje = "success";
            cargarPacientes();
        } catch (SQLException e) {
            mensaje = "Error al desactivar paciente";
            tipoMensaje = "error";
            System.err.println("Error: " + e.getMessage());
        }
    }

    private boolean validarPaciente() {
        if (paciente.getNombre() == null || paciente.getNombre().isEmpty()) {
            mensaje = "El nombre es requerido";
            return false;
        }
        if (paciente.getApellido() == null || paciente.getApellido().isEmpty()) {
            mensaje = "El apellido es requerido";
            return false;
        }
        if (paciente.getIdentidad() == null || paciente.getIdentidad().isEmpty()) {
            mensaje = "La identidad es requerida";
            return false;
        }
        if (paciente.getFechaNacimiento() == null) {
            mensaje = "La fecha de nacimiento es requerida";
            return false;
        }
        return true;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public List<Paciente> getPacientes() {
        return pacientes;
    }

    public void setPacientes(List<Paciente> pacientes) {
        this.pacientes = pacientes;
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

