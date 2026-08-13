package com.sistemahospitalario.beans;

import com.sistemahospitalario.data.Usuario;
import com.sistemahospitalario.services.DashboardService;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import jakarta.faces.context.FacesContext;

import java.io.Serializable;
import java.sql.SQLException;
import java.util.Map;

@Named
@RequestScoped
public class DashboardBean implements Serializable {
    private static final long serialVersionUID = 1L;

    private int totalPacientes;
    private int totalDoctores;
    private int totalCitas;
    private int totalConsultas;
    private int citasPendientes;
    private final DashboardService dashboardService = new DashboardService();

    public DashboardBean() {
        cargarDatos();
    }

    private void cargarDatos() {
        try {
            totalPacientes = dashboardService.getTotalPacientes();
            totalDoctores = dashboardService.getTotalDoctores();
            totalCitas = dashboardService.getTotalCitas();
            totalConsultas = dashboardService.getTotalConsultas();
            citasPendientes = dashboardService.getCitasPendientes();
        } catch (SQLException e) {
            System.err.println("Error al cargar datos del dashboard: " + e.getMessage());
        }
    }

    public Map<String, Integer> getEstadisticasCitasPorEstado() {
        try {
            return dashboardService.getEstadisticasCitasPorEstado();
        } catch (SQLException e) {
            System.err.println("Error al cargar estadísticas: " + e.getMessage());
            return Map.of();
        }
    }

    public boolean esAdmin() {
        FacesContext context = FacesContext.getCurrentInstance();
        Usuario usuario = (Usuario) context.getExternalContext().getSessionMap().get("usuarioLogueado");
        return usuario != null && usuario.getIdRol() == 1;
    }

    public int getTotalPacientes() {
        return totalPacientes;
    }

    public int getTotalDoctores() {
        return totalDoctores;
    }

    public int getTotalCitas() {
        return totalCitas;
    }

    public int getTotalConsultas() {
        return totalConsultas;
    }

    public int getCitasPendientes() {
        return citasPendientes;
    }
}

