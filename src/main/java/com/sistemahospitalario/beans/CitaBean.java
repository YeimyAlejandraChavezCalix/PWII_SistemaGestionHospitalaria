package com.sistemahospitalario.beans;

import com.sistemahospitalario.data.Cita;
import com.sistemahospitalario.data.Doctor;
import com.sistemahospitalario.data.Paciente;
import com.sistemahospitalario.services.CitaService;
import com.sistemahospitalario.services.DoctorService;
import com.sistemahospitalario.services.PacienteService;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Named
@SessionScoped
public class CitaBean implements Serializable {
    private static final long serialVersionUID = 1L;

    private Cita cita = new Cita();
    private List<Cita> citas;
    private List<Paciente> pacientes;
    private List<Doctor> doctores;
    private String mensaje;
    private String tipoMensaje;
    private final CitaService citaService = new CitaService();
    private final PacienteService pacienteService = new PacienteService();
    private final DoctorService doctorService = new DoctorService();

    public CitaBean() {
        cargarDatos();
    }

    public void cargarDatos() {
        cargarCitas();
        cargarPacientes();
        cargarDoctores();
    }

    public void cargarCitas() {
        try {
            citas = citaService.listarTodas();
        } catch (SQLException e) {
            mensaje = "Error al cargar citas";
            tipoMensaje = "error";
            System.err.println("Error: " + e.getMessage());
        }
    }

    public void cargarPacientes() {
        try {
            pacientes = pacienteService.listarTodos();
        } catch (SQLException e) {
            System.err.println("Error al cargar pacientes: " + e.getMessage());
        }
    }

    public void cargarDoctores() {
        try {
            doctores = doctorService.listarTodos();
        } catch (SQLException e) {
            System.err.println("Error al cargar doctores: " + e.getMessage());
        }
    }

    public void prepararNuevaCita() {
        cita = new Cita();
        cita.setActivo(true);
        cita.setEstado("PENDIENTE");
    }

    public void prepararEdicionCita(Cita c) {
        try {
            cita = citaService.obtenerCitaPorId(c.getId());
            if (cita == null) {
                cita = new Cita();
            }
        } catch (SQLException e) {
            mensaje = "Error al cargar cita";
            tipoMensaje = "error";
            System.err.println("Error: " + e.getMessage());
        }
    }

    public void guardarCita() {
        try {
            if (!validarCita()) {
                tipoMensaje = "warn";
                return;
            }

            // Convertir hora de String a LocalTime si es necesario
            if (cita.getHora() == null && cita.getId() == null) {
                mensaje = "Hora requerida";
                tipoMensaje = "warn";
                return;
            }

            if (cita.getId() == null) {
                cita.setActivo(true);
                if (cita.getEstado() == null || cita.getEstado().isEmpty()) {
                    cita.setEstado("PENDIENTE");
                }
                citaService.crearCita(cita);
                mensaje = "Cita creada exitosamente";
            } else {
                citaService.actualizarCita(cita);
                mensaje = "Cita actualizada exitosamente";
            }
            tipoMensaje = "success";
            cargarCitas();
            cita = new Cita();
        } catch (SQLException e) {
            mensaje = "Error al guardar cita";
            tipoMensaje = "error";
            System.err.println("Error: " + e.getMessage());
        }
    }

    public void desactivarCita(Cita c) {
        try {
            citaService.desactivarCita(c.getId());
            mensaje = "Cita desactivada exitosamente";
            tipoMensaje = "success";
            cargarCitas();
        } catch (SQLException e) {
            mensaje = "Error al desactivar cita";
            tipoMensaje = "error";
            System.err.println("Error: " + e.getMessage());
        }
    }

    public void cambiarEstadoCita(Cita c, String nuevoEstado) {
        try {
            citaService.cambiarEstadoCita(c.getId(), nuevoEstado);
            mensaje = "Estado de cita actualizado";
            tipoMensaje = "success";
            cargarCitas();
        } catch (SQLException e) {
            mensaje = "Error al cambiar estado";
            tipoMensaje = "error";
            System.err.println("Error: " + e.getMessage());
        }
    }

    private boolean validarCita() {
        if (cita.getIdPaciente() == null) {
            mensaje = "El paciente es requerido";
            return false;
        }
        if (cita.getIdDoctor() == null) {
            mensaje = "El doctor es requerido";
            return false;
        }
        if (cita.getFecha() == null) {
            mensaje = "La fecha es requerida";
            return false;
        }
        if (cita.getHora() == null) {
            mensaje = "La hora es requerida";
            return false;
        }
        return true;
    }

    public Cita getCita() {
        return cita;
    }

    public void setCita(Cita cita) {
        this.cita = cita;
    }

    public List<Cita> getCitas() {
        return citas;
    }

    public void setCitas(List<Cita> citas) {
        this.citas = citas;
    }

    public List<Paciente> getPacientes() {
        return pacientes;
    }

    public void setPacientes(List<Paciente> pacientes) {
        this.pacientes = pacientes;
    }

    public List<Doctor> getDoctores() {
        return doctores;
    }

    public void setDoctores(List<Doctor> doctores) {
        this.doctores = doctores;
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


