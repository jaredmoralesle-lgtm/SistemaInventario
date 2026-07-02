package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL = "jdbc:mysql://localhost:3307/inventario_db";
    private static final String USER = "root";
    private static final String PASSWORD = "Jared2026!"; // 👈 CAMBIA AQUÍ si tu MySQL tiene contraseña

    public static Connection conectar() {
        Connection conexion = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            conexion = DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("¡Conexión exitosa a la base de datos! 🎉");

        } catch (ClassNotFoundException e) {
            System.out.println("Error: No se encontró el driver de MySQL ❌");
            e.printStackTrace();

        } catch (SQLException e) {
            System.out.println("Error: No se pudo conectar a MySQL ❌");
            e.printStackTrace();
        }

        return conexion;
    }
}