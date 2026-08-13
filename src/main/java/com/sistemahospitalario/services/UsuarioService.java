package com.sistemahospitalario.services;

import com.sistemahospitalario.data.Usuario;
import com.sistemahospitalario.dao.RolDAO;
import com.sistemahospitalario.dao.UsuarioDAO;

import java.sql.SQLException;
import java.util.List;

public class UsuarioService {
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private final RolDAO rolDAO = new RolDAO();

    public int crearUsuario(Usuario usuario) throws SQLException {
        return usuarioDAO.insertar(usuario);
    }

    public void actualizarUsuario(Usuario usuario) throws SQLException {
        usuarioDAO.actualizar(usuario);
    }

    public void desactivarUsuario(int id) throws SQLException {
        usuarioDAO.desactivar(id);
    }

    public Usuario obtenerUsuarioPorId(int id) throws SQLException {
        Usuario usuario = usuarioDAO.buscarPorId(id);
        if (usuario != null && usuario.getIdRol() != null) {
            usuario.setRol(rolDAO.buscarPorId(usuario.getIdRol()));
        }
        return usuario;
    }

    public List<Usuario> listarTodos() throws SQLException {
        List<Usuario> usuarios = usuarioDAO.listarTodos();
        for (Usuario usuario : usuarios) {
            if (usuario.getIdRol() != null) {
                usuario.setRol(rolDAO.buscarPorId(usuario.getIdRol()));
            }
        }
        return usuarios;
    }

    public Usuario autenticar(String usuarioOCorreo, String password) throws SQLException {
        Usuario usuario = usuarioDAO.autenticar(usuarioOCorreo, password);
        if (usuario != null && usuario.getIdRol() != null) {
            usuario.setRol(rolDAO.buscarPorId(usuario.getIdRol()));
        }
        return usuario;
    }

    public boolean validarCredenciales(String usuarioOCorreo, String password) throws SQLException {
        if (usuarioOCorreo == null || usuarioOCorreo.isEmpty() || password == null || password.isEmpty()) {
            return false;
        }
        Usuario usuario = autenticar(usuarioOCorreo, password);
        return usuario != null && usuario.getActivo();
    }
}

