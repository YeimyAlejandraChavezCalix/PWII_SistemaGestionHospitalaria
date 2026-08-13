package com.sistemahospitalario.data;

import java.time.LocalDateTime;

public class Consulta {
    private Integer id;
    private Integer idCita;
    private String diagnostico;
    private String tratamiento;
    private String observaciones;
    private LocalDateTime fechaConsulta;
    private Boolean activo;
    private Cita cita;

    public Consulta() {
    }

    public Consulta(Integer id, Integer idCita, String diagnostico, String tratamiento,
                   String observaciones, LocalDateTime fechaConsulta, Boolean activo) {
        this.id = id;
        this.idCita = idCita;
        this.diagnostico = diagnostico;
        this.tratamiento = tratamiento;
        this.observaciones = observaciones;
        this.fechaConsulta = fechaConsulta;
        this.activo = activo;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getIdCita() {
        return idCita;
    }

    public void setIdCita(Integer idCita) {
        this.idCita = idCita;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public String getTratamiento() {
        return tratamiento;
    }

    public void setTratamiento(String tratamiento) {
        this.tratamiento = tratamiento;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public LocalDateTime getFechaConsulta() {
        return fechaConsulta;
    }

    public void setFechaConsulta(LocalDateTime fechaConsulta) {
        this.fechaConsulta = fechaConsulta;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public Cita getCita() {
        return cita;
    }

    public void setCita(Cita cita) {
        this.cita = cita;
    }

    @Override
    public String toString() {
        return "Consulta{" +
                "id=" + id +
                ", fechaConsulta=" + fechaConsulta +
                '}';
    }
}

