package Gym; 

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class UsuarioDAO {
    
    ConexionDB cn = new ConexionDB();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    public Usuario login(String username, String password) {
        String sql = "SELECT id_usuario, username, nombre, rol FROM usuarios WHERE username = ? AND password = ?";
        Usuario user = null;
        
        try {
            con = cn.getConexion();
            ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            rs = ps.executeQuery();

            if (rs.next()) {
                user = new Usuario();
                user.setId_usuario(rs.getInt("id_usuario"));
                user.setUsername(rs.getString("username"));
                user.setRol(rs.getString("rol"));                
                user.setNombre(rs.getString("nombre")); 
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al validar usuario: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (SQLException ex) {
                System.err.println("Error al cerrar conexión: " + ex);
            }
        }
        return user;
    }   
    
    public boolean agregarUsuario(Usuario user) {
        String sql = "INSERT INTO usuarios (username, password, nombre, rol) VALUES (?, ?, ?, ?)";
        try {
            con = cn.getConexion();
            ps = con.prepareStatement(sql);
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getNombre()); 
            ps.setString(4, user.getRol());
            ps.execute();
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al agregar usuario: " + e.getMessage());
            return false;
        } finally {
             try {
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (SQLException ex) {
                System.err.println("Error al cerrar conexión: " + ex);
            }
        }
    }
    
    public boolean actualizarUsuario(Usuario user) {
        
        String sql;
        boolean actualizaPassword = (user.getPassword() != null && !user.getPassword().isEmpty());

        if (actualizaPassword) {
            sql = "UPDATE usuarios SET username = ?, password = ?, nombre = ?, rol = ? WHERE id_usuario = ?";
        } else {
            sql = "UPDATE usuarios SET username = ?, nombre = ?, rol = ? WHERE id_usuario = ?";
        }

        try {
            con = cn.getConexion();
            ps = con.prepareStatement(sql);
            
            if (actualizaPassword) {
                ps.setString(1, user.getUsername());
                ps.setString(2, user.getPassword());  
                ps.setString(3, user.getNombre());
                ps.setString(4, user.getRol());
                ps.setInt(5, user.getId_usuario());
            } else {
                ps.setString(1, user.getUsername());
                ps.setString(2, user.getNombre());
                ps.setString(3, user.getRol());
                ps.setInt(4, user.getId_usuario());
            }
            
            ps.execute();
            return true;
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar usuario: " + e.getMessage());
            return false;
            
        } finally {
            try {
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (SQLException ex) {
                System.err.println("Error al cerrar conexión: " + ex);
            }
        }
    }

    public boolean eliminarUsuario(int id) {
        String sql = "DELETE FROM usuarios WHERE id_usuario = ?";
        try {
            con = cn.getConexion();
            ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.execute(); 
            return true; 
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar usuario: " + e.getMessage());
            return false; 
        } finally {
             try {
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (SQLException ex) {
                System.err.println("Error al cerrar conexión: " + ex);
            }
        }
    }
    
    public DefaultTableModel listarUsuarios() {
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Username");      
        modelo.addColumn("Nombre"); 
        modelo.addColumn("Rol");       
        
        String sql = "SELECT id_usuario, username, nombre, rol FROM usuarios";
        
        try {
            con = cn.getConexion();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Object[] fila = new Object[4];
                fila[0] = rs.getInt("id_usuario");
                fila[1] = rs.getString("username");               
                fila[2] = rs.getString("nombre"); 
                fila[3] = rs.getString("rol");
                modelo.addRow(fila);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar usuarios: " + e);
        } finally {
             try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (SQLException ex) {
                System.err.println("Error al cerrar conexión: " + ex);
            }
        }
        return modelo;
    }
}