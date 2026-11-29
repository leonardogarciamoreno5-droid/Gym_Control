package Gym;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class ConexionDB {
    
    private static final String URL = "jdbc:mysql://localhost:3306/gym_control";
    private static final String USUARIO = "root";
    private static final String PASSWORD = ""; // Vacía por defecto en XAMPP
    
    private Connection con = null;

    public Connection getConexion() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = (Connection) DriverManager.getConnection(URL, USUARIO, PASSWORD);
        } catch (ClassNotFoundException | SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al conectar a la base de datos: " + e.getMessage());
            System.err.println("Error de conexión: " + e);
        }
        return con;
    }
}