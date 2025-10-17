package com.api.usuarios.controllers;

import com.api.usuarios.models.Usuario;
import com.api.usuarios.services.UsuarioService;
import io.javalin.http.Context;
import java.util.HashMap;
import java.util.Map;

public class UsuarioController {
    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    public void listarTodos(Context ctx) {
        try {
            ctx.json(service.listarTodos());
        } catch (Exception e) {
            ctx.status(500).json(crearRespuestaError(e.getMessage()));
        }
    }

    public void obtenerPorId(Context ctx) {
        try {
            Long id = Long.parseLong(ctx.pathParam("id"));
            ctx.json(service.obtenerPorId(id));
        } catch (NumberFormatException e) {
            ctx.status(400).json(crearRespuestaError("ID inválido"));
        } catch (RuntimeException e) {
            ctx.status(404).json(crearRespuestaError(e.getMessage()));
        } catch (Exception e) {
            ctx.status(500).json(crearRespuestaError(e.getMessage()));
        }
    }

    public void crear(Context ctx) {
        try {
            Usuario usuario = ctx.bodyAsClass(Usuario.class);
            Usuario nuevoUsuario = service.crear(usuario);
            ctx.status(201).json(nuevoUsuario);
        } catch (RuntimeException e) {
            ctx.status(400).json(crearRespuestaError(e.getMessage()));
        } catch (Exception e) {
            ctx.status(500).json(crearRespuestaError(e.getMessage()));
        }
    }

    public void actualizar(Context ctx) {
        try {
            Long id = Long.parseLong(ctx.pathParam("id"));
            Usuario usuario = ctx.bodyAsClass(Usuario.class);
            Usuario usuarioActualizado = service.actualizar(id, usuario);
            ctx.json(usuarioActualizado);
        } catch (NumberFormatException e) {
            ctx.status(400).json(crearRespuestaError("ID inválido"));
        } catch (RuntimeException e) {
            ctx.status(404).json(crearRespuestaError(e.getMessage()));
        } catch (Exception e) {
            ctx.status(500).json(crearRespuestaError(e.getMessage()));
        }
    }

    public void eliminar(Context ctx) {
        try {
            Long id = Long.parseLong(ctx.pathParam("id"));
            service.eliminar(id);
            ctx.json(crearRespuestaExito("Usuario eliminado exitosamente"));
        } catch (NumberFormatException e) {
            ctx.status(400).json(crearRespuestaError("ID inválido"));
        } catch (RuntimeException e) {
            ctx.status(404).json(crearRespuestaError(e.getMessage()));
        } catch (Exception e) {
            ctx.status(500).json(crearRespuestaError(e.getMessage()));
        }
    }

    private Map<String, Object> crearRespuestaError(String mensaje) {
        Map<String, Object> response = new HashMap<>();
        response.put("success", false);
        response.put("message", mensaje);
        return response;
    }

    private Map<String, Object> crearRespuestaExito(String mensaje) {
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", mensaje);
        return response;
    }
}