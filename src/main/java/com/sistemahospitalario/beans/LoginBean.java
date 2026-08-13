package com.sistemahospitalario.beans;

import com.sistemahospitalario.data.Usuario;
import com.sistemahospitalario.services.UsuarioService;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import jakarta.faces.context.FacesContext;

import java.io.Serializable;
import java.sql.SQLException;

@Named
@SessionScoped
public class LoginBean implements Serializable {
    private static final long serialVersionUID = 1L;

    private String usuario;
    private String password;
    private String mensaje;
    private String tipoMensaje;

    private final UsuarioService usuarioService = new UsuarioService();

    public LoginBean() {
    }

    public String autenticar() {
        try {
            if (usuario == null || usuario.isEmpty()
                    || password == null || password.isEmpty()) {

                mensaje = "Por favor ingrese usuario y contraseña";
                tipoMensaje = "warn";
                return null;
            }

            Usuario usuarioAutenticado =
                    usuarioService.autenticar(usuario, password);

            if (usuarioAutenticado != null
                    && usuarioAutenticado.getActivo()) {

                FacesContext context =
                        FacesContext.getCurrentInstance();

                context.getExternalContext()
                        .getSessionMap()
                        .put("usuarioLogueado", usuarioAutenticado);

                return "dashboard?faces-redirect=true";

            } else {
                mensaje = "Usuario o contraseña incorrectos, o usuario inactivo";
                tipoMensaje = "error";
                password = "";
            }

        } catch (SQLException e) {

            mensaje = "Error al conectarse a la base de datos";
            tipoMensaje = "error";

            System.err.println(
                    "Error en autenticación: " + e.getMessage()
            );

        } catch (Exception e) {

            mensaje = "Error al procesar la solicitud";
            tipoMensaje = "error";

            System.err.println(
                    "Error inesperado: " + e.getMessage()
            );
        }

        return null;
    }

    public String cerrarSesion() {

        FacesContext context =
                FacesContext.getCurrentInstance();

        // Destruir completamente la sesión actual
        context.getExternalContext().invalidateSession();

        // Regresar al login
        return "/index.xhtml?faces-redirect=true";
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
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