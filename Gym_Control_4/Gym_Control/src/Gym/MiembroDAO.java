package Gym;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date; 
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class MiembroDAO {

    ConexionDB cn = new ConexionDB();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    public boolean agregarMiembro(Miembro miembro) {
        String sql = "INSERT INTO miembros (nombre, apellido, telefono, email) VALUES (?, ?, ?, ?)";
        
        try {
            con = cn.getConexion();
            ps = con.prepareStatement(sql);
            ps.setString(1, miembro.getNombre());
            ps.setString(2, miembro.getApellido());
            ps.setString(3, miembro.getTelefono());
            ps.setString(4, miembro.getEmail());
            
            ps.execute();
            return true;
        } catch (SQLException e) {
            if (e.getMessage().contains("Duplicate entry")) {
                JOptionPane.showMessageDialog(null, "El teléfono " + miembro.getTelefono() + " ya está registrado.");
            } else {
                JOptionPane.showMessageDialog(null, "Error al guardar miembro: " + e.getMessage());
            }
            return false;
        }
    }

    public boolean actualizarMiembro(Miembro miembro) {
        String sql = "UPDATE miembros SET nombre = ?, apellido = ?, telefono = ?, email = ?, fecha_fin_membresia = ? WHERE id_miembro = ?";
        
        try {
            con = cn.getConexion();
            ps = con.prepareStatement(sql);
            
            ps.setString(1, miembro.getNombre());
            ps.setString(2, miembro.getApellido());
            ps.setString(3, miembro.getTelefono());
            ps.setString(4, miembro.getEmail());
            ps.setDate(5, miembro.getFecha_fin_membresia());
            ps.setInt(6, miembro.getId_miembro());
            
            ps.execute();
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar miembro: " + e.getMessage());
            return false;
        }
    }
    
    public boolean eliminarMiembro(int id) {
    // Definimos las 3 sentencias SQL necesarias
    String sqlAsistencias = "DELETE FROM asistencias WHERE id_miembro_fk = ?";
    String sqlPagos = "DELETE FROM pagos WHERE id_miembro_fk = ?";
    String sqlMiembro = "DELETE FROM miembros WHERE id_miembro = ?";
    
    try {
        con = cn.getConexion();
        
        // 1. Primero borramos las asistencias
        ps = con.prepareStatement(sqlAsistencias);
        ps.setInt(1, id);
        ps.executeUpdate();
        
        // 2. Luego borramos los pagos
        ps = con.prepareStatement(sqlPagos);
        ps.setInt(1, id);
        ps.executeUpdate();
        
        // 3. Finalmente, ya que está limpio, borramos al miembro
        ps = con.prepareStatement(sqlMiembro);
        ps.setInt(1, id);
        ps.execute();
        
        return true;
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Error al eliminar miembro: " + e.getMessage());
        return false;
    }
}

    public Miembro buscarMiembro(String criterio) {
        Miembro miembro = null;
        String sql = "SELECT * FROM miembros WHERE id_miembro = ? OR telefono = ? OR CONCAT(nombre, ' ', apellido) LIKE ?";
        
        try {
            con = cn.getConexion();
            ps = con.prepareStatement(sql);
            ps.setString(1, criterio); 
            ps.setString(2, criterio); 
            ps.setString(3, "%" + criterio + "%"); 
            
            rs = ps.executeQuery();
            
            if (rs.next()) {
                miembro = new Miembro();
                miembro.setId_miembro(rs.getInt("id_miembro"));
                miembro.setNombre(rs.getString("nombre"));
                miembro.setApellido(rs.getString("apellido"));
                miembro.setTelefono(rs.getString("telefono"));
                miembro.setEmail(rs.getString("email"));
                miembro.setFecha_registro(rs.getDate("fecha_registro"));
                miembro.setFecha_fin_membresia(rs.getDate("fecha_fin_membresia"));
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar miembro: " + e);
        }
        return miembro;
    }

    private DefaultTableModel crearModeloMiembros() {
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("Apellido");
        modelo.addColumn("Teléfono");
        modelo.addColumn("Email");
        modelo.addColumn("Registro");
        modelo.addColumn("Fin Membresía");
        return modelo;
    }

    public DefaultTableModel listarMiembrosActivos() {
        DefaultTableModel modelo = crearModeloMiembros();
        String sql = "SELECT * FROM miembros WHERE fecha_fin_membresia >= CURDATE() ORDER BY fecha_fin_membresia ASC";
        
        try {
            con = cn.getConexion();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            
            while (rs.next()) {
                Object[] fila = new Object[7];
                fila[0] = rs.getInt("id_miembro");
                fila[1] = rs.getString("nombre");
                fila[2] = rs.getString("apellido");
                fila[3] = rs.getString("telefono");
                fila[4] = rs.getString("email");
                fila[5] = rs.getDate("fecha_registro");
                
                Date fechaFin = rs.getDate("fecha_fin_membresia");
                if (fechaFin == null) {
                    fila[6] = "Sin Membresía";
                } else {
                    fila[6] = fechaFin;
                }
                
                modelo.addRow(fila);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar activos: " + e);
        }
        return modelo;
    }

    public DefaultTableModel listarMiembrosVencidos() {
        DefaultTableModel modelo = crearModeloMiembros();
        String sql = "SELECT * FROM miembros WHERE fecha_fin_membresia < CURDATE() OR fecha_fin_membresia IS NULL ORDER BY fecha_fin_membresia DESC";
        
        try {
            con = cn.getConexion();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            
            while (rs.next()) {
                Object[] fila = new Object[7];
                fila[0] = rs.getInt("id_miembro");
                fila[1] = rs.getString("nombre");
                fila[2] = rs.getString("apellido");
                fila[3] = rs.getString("telefono");
                fila[4] = rs.getString("email");
                fila[5] = rs.getDate("fecha_registro");                
                Date fechaFin = rs.getDate("fecha_fin_membresia");
                if (fechaFin == null) {
                    fila[6] = "Sin Membresía";
                } else {
                    fila[6] = fechaFin;
                }

                modelo.addRow(fila);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar vencidos: " + e);
        }
        return modelo;
    }
}