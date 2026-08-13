package com.sistemahospitalario.beans;

import com.sistemahospitalario.data.Usuario;
import com.sistemahospitalario.services.UsuarioService;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import jakarta.faces.context.FacesContext;

import java.io.Serializable;
import java.sql.SQLException;
import java.util.List;

@Named
@SessionScoped
public class UsuarioBean implements Serializable {
    private static final long serialVersionUID = 1L;

    private Usuario usuario = new Usuario();
    private List<Usuario> usuarios;
    private String mensaje;
    private String tipoMensaje;
    private final UsuarioService usuarioService = new UsuarioService();

    public UsuarioBean() {
        cargarUsuarios();
    }

    public void cargarUsuarios() {
        try {
            usuarios = usuarioService.listarTodos();
        } catch (SQLException e) {
            mensaje = "Error al cargar usuarios";
            tipoMensaje = "error";
            System.err.println("Error: " + e.getMessage());
        }
    }

    public void prepararNuevoUsuario() {
        usuario = new Usuario();
        usuario.setActivo(true);
    }

    public void prepararEdicionUsuario(Usuario u) {
        try {
            usuario = usuarioService.obtenerUsuarioPorId(u.getId());
            if (usuario == null) {
                usuario = new Usuario();
            }
        } catch (SQLException e) {
            mensaje = "Error al cargar usuario";
            tipoMensaje = "error";
            System.err.println("Error: " + e.getMessage());
        }
    }

    public void guardarUsuario() {
        try {
            if (!validarUsuario()) {
                tipoMensaje = "warn";
                return;
            }

            if (usuario.getId() == null) {
                usuario.setActivo(true);
                usuarioService.crearUsuario(usuario);
                mensaje = "Usuario creado exitosamente";
            } else {
                usuarioService.actualizarUsuario(usuario);
                mensaje = "Usuario actualizado exitosamente";
            }
            tipoMensaje = "success";
            cargarUsuarios();
            usuario = new Usuario();
        } catch (SQLException e) {
            mensaje = "Error al guardar usuario";
            tipoMensaje = "error";
            System.err.println("Error: " + e.getMessage());
        }
    }

    public void desactivarUsuario(Usuario u) {
        try {
            usuarioService.desactivarUsuario(u.getId());
            mensaje = "Usuario desactivado exitosamente";
            tipoMensaje = "success";
            cargarUsuarios();
        } catch (SQLException e) {
            mensaje = "Error al desactivar usuario";
            tipoMensaje = "error";
            System.err.println("Error: " + e.getMessage());
        }
    }

    private boolean validarUsuario() {
        if (usuario.getNombre() == null || usuario.getNombre().isEmpty()) {
            mensaje = "El nombre es requerido";
            return false;
        }
        if (usuario.getUsuario() == null || usuario.getUsuario().isEmpty()) {
            mensaje = "El usuario es requerido";
            return false;
        }
        if (usuario.getPassword() == null || usuario.getPassword().isEmpty()) {
            mensaje = "La contraseña es requerida";
            return false;
        }
        if (usuario.getIdRol() == null) {
            mensaje = "El rol es requerido";
            return false;
        }
        return true;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(List<Usuario> usuarios) {
        this.usuarios = usuarios;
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

    public boolean esAdmin() {
        FacesContext context = FacesContext.getCurrentInstance();
        Usuario usuarioLogueado = (Usuario) context.getExternalContext().getSessionMap().get("usuarioLogueado");
        return usuarioLogueado != null && usuarioLogueado.getIdRol() == 1;
    }
}

