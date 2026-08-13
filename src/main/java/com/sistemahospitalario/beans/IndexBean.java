package com.sistemahospitalario.beans;

import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

import java.io.IOException;
import java.io.Serializable;

@Named
@SessionScoped
public class IndexBean implements Serializable {
    private static final long serialVersionUID = 1L;

    public void redirigir() {
        try {
            FacesContext context = FacesContext.getCurrentInstance();
            Object usuario = context.getExternalContext().getSessionMap().get("usuarioLogueado");

            if (usuario != null) {
                // Si hay sesión activa, ir al dashboard
                context.getExternalContext().redirect(context.getExternalContext().getRequestContextPath() + "/pages/dashboard.xhtml");
            } else {
                // Si no hay sesión, ir al login
                context.getExternalContext().redirect(context.getExternalContext().getRequestContextPath() + "/pages/login.xhtml");
            }
        } catch (IOException e) {
            System.err.println("Error al redirigir: " + e.getMessage());
        }
    }
}


