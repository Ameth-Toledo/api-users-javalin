package com.api.usuarios;

import com.api.usuarios.config.DatabaseConfig;
import com.api.usuarios.controllers.UsuarioController;
import com.api.usuarios.repositories.UsuarioRepository;
import com.api.usuarios.routes.UsuarioRoutes;
import com.api.usuarios.services.UsuarioService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import io.javalin.Javalin;
import io.javalin.json.JavalinJackson;
import java.sql.Connection;

public class Main {
    public static void main(String[] args) {
        try {
            // Configurar ObjectMapper para manejar LocalDateTime
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.registerModule(new JavaTimeModule());
            objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
            
            // Obtener conexión a la base de datos
            Connection conexion = DatabaseConfig.getConnection();
            
            // Inyección de dependencias
            UsuarioRepository repository = new UsuarioRepository(conexion);
            UsuarioService service = new UsuarioService(repository);
            UsuarioController controller = new UsuarioController(service);
            
            // Crear y configurar aplicación Javalin
            Javalin app = Javalin.create(config -> {
                config.jsonMapper(new JavalinJackson(objectMapper));
                config.plugins.enableCors(cors -> cors.add(it -> it.anyHost()));
            }).start(8080);
            
            // Registrar rutas
            UsuarioRoutes.register(app, controller);
            
            // Mensajes de inicio
            System.out.println("\n🚀 Servidor Javalin iniciado en http://localhost:8080");
            System.out.println("📡 API disponible en http://localhost:8080/api/usuarios");
            System.out.println("📚 Documentación en http://localhost:8080\n");
            
            // Hook para cerrar la conexión al detener el servidor
            Runtime.getRuntime().addShutdownHook(new Thread(() -> {
                System.out.println("\n🛑 Cerrando servidor...");
                DatabaseConfig.closeConnection();
                app.stop();
            }));
            
        } catch (Exception e) {
            System.err.println("❌ Error al iniciar el servidor: " + e.getMessage());
            e.printStackTrace();
        }
    }
}