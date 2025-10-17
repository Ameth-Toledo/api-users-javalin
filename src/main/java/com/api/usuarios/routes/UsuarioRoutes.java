package com.api.usuarios.routes;

import com.api.usuarios.controllers.UsuarioController;
import io.javalin.Javalin;

public class UsuarioRoutes {
    
    public static void register(Javalin app, UsuarioController controller) {
        // Ruta principal - Información de la API
        app.get("/", ctx -> {
            ctx.json(java.util.Map.of(
                "message", "API de Usuarios - Javalin",
                "version", "1.0.0",
                "endpoints", java.util.Map.of(
                    "GET", "/api/usuarios - Listar todos los usuarios",
                    "GET by ID", "/api/usuarios/{id} - Obtener usuario por ID",
                    "POST", "/api/usuarios - Crear nuevo usuario",
                    "PUT", "/api/usuarios/{id} - Actualizar usuario",
                    "DELETE", "/api/usuarios/{id} - Eliminar usuario"
                )
            ));
        });
        
        // CRUD de usuarios
        app.get("/api/usuarios", controller::listarTodos);
        app.get("/api/usuarios/{id}", controller::obtenerPorId);
        app.post("/api/usuarios", controller::crear);
        app.put("/api/usuarios/{id}", controller::actualizar);
        app.delete("/api/usuarios/{id}", controller::eliminar);
    }
}
