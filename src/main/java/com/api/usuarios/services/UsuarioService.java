package com.api.usuarios.services;

import com.api.usuarios.models.Usuario;
import com.api.usuarios.repositories.UsuarioRepository;
import java.sql.SQLException;
import java.util.List;

public class UsuarioService {
    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public List<Usuario> listarTodos() throws SQLException {
        return repository.obtenerTodos();
    }

    public Usuario obtenerPorId(Long id) throws SQLException {
        Usuario usuario = repository.obtenerPorId(id);
        if (usuario == null) {
            throw new RuntimeException("Usuario no encontrado con id: " + id);
        }
        return usuario;
    }

    public Usuario crear(Usuario usuario) throws SQLException {
        validarUsuario(usuario);
        
        if (repository.existeEmail(usuario.getEmail())) {
            throw new RuntimeException("El email ya está registrado");
        }
        
        return repository.crear(usuario);
    }

    public Usuario actualizar(Long id, Usuario usuario) throws SQLException {
        validarUsuario(usuario);
        
        Usuario usuarioExistente = repository.obtenerPorId(id);
        if (usuarioExistente == null) {
            throw new RuntimeException("Usuario no encontrado con id: " + id);
        }
        
        return repository.actualizar(id, usuario);
    }

    public void eliminar(Long id) throws SQLException {
        Usuario usuario = repository.obtenerPorId(id);
        if (usuario == null) {
            throw new RuntimeException("Usuario no encontrado con id: " + id);
        }
        
        repository.eliminar(id);
    }

    private void validarUsuario(Usuario usuario) {
        if (usuario.getNombre() == null || usuario.getNombre().trim().isEmpty()) {
            throw new RuntimeException("El nombre es obligatorio");
        }
        
        if (usuario.getEmail() == null || !usuario.getEmail().contains("@")) {
            throw new RuntimeException("Email inválido");
        }
        
        if (usuario.getEdad() == null || usuario.getEdad() < 0 || usuario.getEdad() > 150) {
            throw new RuntimeException("La edad debe estar entre 0 y 150");
        }
    }
}