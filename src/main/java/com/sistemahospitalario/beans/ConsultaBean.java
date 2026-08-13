package com.sistemahospitalario.beans;

import com.sistemahospitalario.data.Consulta;
import com.sistemahospitalario.data.Cita;
import com.sistemahospitalario.services.ConsultaService;
import com.sistemahospitalario.services.CitaService;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

@Named
@SessionScoped
public class ConsultaBean implements Serializable {
    private static final long serialVersionUID = 1L;

    private Consulta consulta = new Consulta();
    private List<Consulta> consultas;
    private List<Cita> citas;
    private String mensaje;
    private String tipoMensaje;

    private final ConsultaService consultaService = new ConsultaService();
    private final CitaService citaService = new CitaService();

    public ConsultaBean() {
        cargarDatos();
    }

    public void cargarDatos() {
        cargarConsultas();
        cargarCitas();
    }

    public void cargarConsultas() {
        try {
            consultas = consultaService.listarTodas();
        } catch (SQLException e) {
            mensaje = "Error al cargar consultas";
            tipoMensaje = "error";
            System.err.println("Error al cargar consultas: " + e.getMessage());
        }
    }

    public void cargarCitas() {
        try {
            citas = citaService.listarTodas();
        } catch (SQLException e) {
            mensaje = "Error al cargar citas";
            tipoMensaje = "error";
            System.err.println("Error al cargar citas: " + e.getMessage());
        }
    }

    public void prepararNuevaConsulta() {
        consulta = new Consulta();
        consulta.setActivo(true);
        consulta.setFechaConsulta(LocalDateTime.now());

        // Recargar las citas para que aparezcan las citas
        // creadas recientemente en el formulario de Consultas.
        cargarCitas();
    }

    public void prepararEdicionConsulta(Consulta c) {
        try {
            consulta = consultaService.obtenerConsultaPorId(c.getId());

            if (consulta == null) {
                consulta = new Consulta();
            }

        } catch (SQLException e) {
            mensaje = "Error al cargar consulta";
            tipoMensaje = "error";
            System.err.println("Error al cargar consulta: " + e.getMessage());
        }
    }

    public void guardarConsulta() {
        try {
            if (!validarConsulta()) {
                tipoMensaje = "warn";
                return;
            }

            if (consulta.getId() == null) {
                consulta.setActivo(true);

                if (consulta.getFechaConsulta() == null) {
                    consulta.setFechaConsulta(LocalDateTime.now());
                }

                consultaService.crearConsulta(consulta);
                mensaje = "Consulta creada exitosamente";

            } else {
                consultaService.actualizarConsulta(consulta);
                mensaje = "Consulta actualizada exitosamente";
            }

            tipoMensaje = "success";

            cargarConsultas();

            consulta = new Consulta();

        } catch (SQLException e) {
            mensaje = "Error al guardar consulta";
            tipoMensaje = "error";
            System.err.println("Error al guardar consulta: " + e.getMessage());
        }
    }

    public void desactivarConsulta(Consulta c) {
        try {
            consultaService.desactivarConsulta(c.getId());

            mensaje = "Consulta desactivada exitosamente";
            tipoMensaje = "success";

            cargarConsultas();

        } catch (SQLException e) {
            mensaje = "Error al desactivar consulta";
            tipoMensaje = "error";
            System.err.println("Error al desactivar consulta: " + e.getMessage());
        }
    }

    private boolean validarConsulta() {
        if (consulta.getIdCita() == null) {
            mensaje = "La cita es requerida";
            return false;
        }

        return true;
    }

    public Consulta getConsulta() {
        return consulta;
    }

    public void setConsulta(Consulta consulta) {
        this.consulta = consulta;
    }

    public List<Consulta> getConsultas() {
        return consultas;
    }

    public void setConsultas(List<Consulta> consultas) {
        this.consultas = consultas;
    }

    public List<Cita> getCitas() {
        return citas;
    }

    public void setCitas(List<Cita> citas) {
        this.citas = citas;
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