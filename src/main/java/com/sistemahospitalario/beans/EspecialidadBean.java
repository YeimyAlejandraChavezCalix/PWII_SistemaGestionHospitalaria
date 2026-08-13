package com.sistemahospitalario.beans;

import com.sistemahospitalario.data.Especialidad;
import com.sistemahospitalario.services.EspecialidadService;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.sql.SQLException;
import java.util.List;

@Named
@SessionScoped
public class EspecialidadBean implements Serializable {
    private static final long serialVersionUID = 1L;

    private Especialidad especialidad = new Especialidad();
    private List<Especialidad> especialidades;
    private String mensaje;
    private String tipoMensaje;
    private final EspecialidadService especialidadService = new EspecialidadService();

    public EspecialidadBean() {
        cargarEspecialidades();
    }

    public void cargarEspecialidades() {
        try {
            especialidades = especialidadService.listarTodasInclusoInactivas();
        } catch (SQLException e) {
            mensaje = "Error al cargar especialidades";
            tipoMensaje = "error";
            System.err.println("Error: " + e.getMessage());
        }
    }

    public void prepararNuevaEspecialidad() {
        especialidad = new Especialidad();
        especialidad.setActivo(true);
    }

    public void prepararEdicionEspecialidad(Especialidad e) {
        try {
            especialidad = especialidadService.obtenerEspecialidadPorId(e.getId());
            if (especialidad == null) {
                especialidad = new Especialidad();
            }
        } catch (SQLException ex) {
            mensaje = "Error al cargar especialidad";
            tipoMensaje = "error";
            System.err.println("Error: " + ex.getMessage());
        }
    }

    public void guardarEspecialidad() {
        try {
            if (!validarEspecialidad()) {
                tipoMensaje = "warn";
                return;
            }

            if (especialidad.getId() == null) {
                especialidad.setActivo(true);
                especialidadService.crearEspecialidad(especialidad);
                mensaje = "Especialidad creada exitosamente";
            } else {
                especialidadService.actualizarEspecialidad(especialidad);
                mensaje = "Especialidad actualizada exitosamente";
            }
            tipoMensaje = "success";
            cargarEspecialidades();
            especialidad = new Especialidad();
        } catch (SQLException e) {
            mensaje = "Error al guardar especialidad";
            tipoMensaje = "error";
            System.err.println("Error: " + e.getMessage());
        }
    }

    public void desactivarEspecialidad(Especialidad e) {
        try {
            especialidadService.desactivarEspecialidad(e.getId());
            mensaje = "Especialidad desactivada exitosamente";
            tipoMensaje = "success";
            cargarEspecialidades();
        } catch (SQLException ex) {
            mensaje = "Error al desactivar especialidad";
            tipoMensaje = "error";
            System.err.println("Error: " + ex.getMessage());
        }
    }

    private boolean validarEspecialidad() {
        if (especialidad.getNombre() == null || especialidad.getNombre().isEmpty()) {
            mensaje = "El nombre es requerido";
            return false;
        }
        return true;
    }

    public Especialidad getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(Especialidad especialidad) {
        this.especialidad = especialidad;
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

