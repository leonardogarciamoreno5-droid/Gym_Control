package Gym;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class AsistenciaDAO {
    
    ConexionDB cn = new ConexionDB();
    Connection con;
    PreparedStatement ps;
    
    public void registrarAsistencia(int idMiembro) {
       String sql = "INSERT INTO asistencias (id_miembro_fk, fecha_hora_entrada) VALUES (?, NOW())";
        
        try {
            con = cn.getConexion();
            ps = con.prepareStatement(sql);
            ps.setInt(1, idMiembro);
            ps.execute();
            
        } catch (SQLException e) {
            System.err.println("Error al registrar asistencia: " + e.getMessage());
        } finally {
        }
    }
}
