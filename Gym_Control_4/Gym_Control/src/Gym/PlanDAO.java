package Gym;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class PlanDAO {
    
    ConexionDB cn = new ConexionDB();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    public boolean agregarPlan(Plan plan) {
        String sql = "INSERT INTO planes (nombre_plan, duracion_dias, precio) VALUES (?, ?, ?)";
        try {
            con = cn.getConexion();
            ps = con.prepareStatement(sql);
            ps.setString(1, plan.getNombre_plan());
            ps.setInt(2, plan.getDuracion_dias());
            ps.setDouble(3, plan.getPrecio());
            ps.execute();
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al guardar plan: " + e.getMessage());
            return false;
        } finally {
        }
    }

    public boolean actualizarPlan(Plan plan) {
        String sql = "UPDATE planes SET nombre_plan = ?, duracion_dias = ?, precio = ? WHERE id_plan = ?";
        try {
            con = cn.getConexion();
            ps = con.prepareStatement(sql);
            ps.setString(1, plan.getNombre_plan());
            ps.setInt(2, plan.getDuracion_dias());
            ps.setDouble(3, plan.getPrecio());
            ps.setInt(4, plan.getId_plan());
            ps.execute();
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar plan: " + e.getMessage());
            return false;
        } finally {
        }
    }

    public boolean eliminarPlan(int id) {
    // Primero borramos los pagos asociados a este plan, luego el plan
    String sqlPagos = "DELETE FROM pagos WHERE id_plan_fk = ?";
    String sqlPlan = "DELETE FROM planes WHERE id_plan = ?";
    
    try {
        con = cn.getConexion();
        
        // 1. Borrar historial de pagos de este plan
        ps = con.prepareStatement(sqlPagos);
        ps.setInt(1, id);
        ps.executeUpdate();
        
        // 2. Borrar el plan
        ps = con.prepareStatement(sqlPlan);
        ps.setInt(1, id);
        ps.execute();
        
        return true;
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Error al eliminar plan: " + e.getMessage());
        return false;
    } finally {
        // Opcional: cerrar conexiones si no usas un pool
    }
}

    public List<Plan> listarPlanes() {
        List<Plan> listaPlanes = new ArrayList<>();
        String sql = "SELECT * FROM planes";
        
        try {
            con = cn.getConexion();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            
            while (rs.next()) {
                Plan plan = new Plan();
                plan.setId_plan(rs.getInt("id_plan"));
                plan.setNombre_plan(rs.getString("nombre_plan"));
                plan.setDuracion_dias(rs.getInt("duracion_dias"));
                plan.setPrecio(rs.getDouble("precio"));
                listaPlanes.add(plan);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar planes: " + e);
        } finally {
        }
        return listaPlanes;
    }
}
