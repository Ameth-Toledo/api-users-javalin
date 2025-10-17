package com.api.usuarios.config;

import io.github.cdimascio.dotenv.Dotenv;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConfig {
    private static Dotenv dotenv;
    private static Connection connection;

    static {
        try {
            dotenv = Dotenv.configure()
                    .directory(System.getProperty("user.dir"))
                    .ignoreIfMissing()
                    .load();
            
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("Error: Driver MySQL no encontrado");
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            String host = dotenv.get("HOST", "localhost");
            String port = dotenv.get("PORT", "3306");
            String dbName = dotenv.get("DB_NAME", "java");
            String user = dotenv.get("DB_USER", "root");
            String password = dotenv.get("DB_PASSWORD", "");

            String url = String.format("jdbc:mysql://%s:%s/%s?useSSL=false&serverTimezone=UTC", 
                host, port, dbName);
            
            connection = DriverManager.getConnection(url, user, password);
            System.out.println("✓ Conexión exitosa a la base de datos");
        }
        return connection;
    }

    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("✓ Conexión cerrada correctamente");
            }
        } catch (SQLException e) {
            System.err.println("Error al cerrar la conexión: " + e.getMessage());
        }
    }
}