package Gym;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate; 
import java.sql.Date;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class PagoDAO {
    
    ConexionDB cn = new ConexionDB();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;
    
    public boolean procesarPago(int idMiembro, int idPlan, int idUsuarioCajero) {
        
        con = cn.getConexion();
        if (con == null) return false;

        try {
            con.setAutoCommit(false); 
            String sqlPlan = "SELECT duracion_dias, precio FROM planes WHERE id_plan = ?";
            ps = con.prepareStatement(sqlPlan);
            ps.setInt(1, idPlan);
            rs = ps.executeQuery();
            if (!rs.next()) {
                JOptionPane.showMessageDialog(null, "Error: Plan no encontrado.");
                con.rollback();
                return false;
            }
            int duracionDias = rs.getInt("duracion_dias");
            double precioPlan = rs.getDouble("precio");
            String sqlMiembro = "SELECT fecha_fin_membresia FROM miembros WHERE id_miembro = ?";
            ps = con.prepareStatement(sqlMiembro);
            ps.setInt(1, idMiembro);
            rs = ps.executeQuery();
            if (!rs.next()) {
                JOptionPane.showMessageDialog(null, "Error: Miembro no encontrado.");
                con.rollback();
                return false;
            }
            Date fechaFinActual = rs.getDate("fecha_fin_membresia");
            LocalDate nuevaFechaFin;
            LocalDate hoy = LocalDate.now();

            if (fechaFinActual == null || fechaFinActual.toLocalDate().isBefore(hoy)) {
                nuevaFechaFin = hoy.plusDays(duracionDias);
            } else {
                nuevaFechaFin = fechaFinActual.toLocalDate().plusDays(duracionDias);
            }
            
            String sqlInsertPago = "INSERT INTO pagos (id_miembro_fk, id_plan_fk, id_usuario_fk, monto_pagado, fecha_pago) VALUES (?, ?, ?, ?, NOW())";
            ps = con.prepareStatement(sqlInsertPago);
            ps.setInt(1, idMiembro);
            ps.setInt(2, idPlan);
            ps.setInt(3, idUsuarioCajero);
            ps.setDouble(4, precioPlan);
            ps.executeUpdate();
            String sqlUpdateMiembro = "UPDATE miembros SET fecha_fin_membresia = ? WHERE id_miembro = ?";
            ps = con.prepareStatement(sqlUpdateMiembro);
            ps.setDate(1, Date.valueOf(nuevaFechaFin)); // Convertir LocalDate a sql.Date
            ps.setInt(2, idMiembro);
            ps.executeUpdate();
            con.commit(); 
            return true;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error en la transacción: " + e.getMessage());
            try {
                if (con != null) con.rollback();
            } catch (SQLException ex) {
                System.err.println("Error al hacer rollback: " + ex);
            }
            return false;
        } finally {
        }
    }
    
    public DefaultTableModel reporteIngresos(Date fechaInicio, Date fechaFin) {
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("ID Pago");
        modelo.addColumn("Fecha");
        modelo.addColumn("Miembro");
        modelo.addColumn("Plan");
        modelo.addColumn("Monto");
        modelo.addColumn("Cajero");
        
        String sql = "SELECT p.id_pago, p.fecha_pago, CONCAT(m.nombre, ' ', m.apellido) AS miembro, " +
                     "pl.nombre_plan, p.monto_pagado, u.nombre AS cajero " +
                     "FROM pagos p " +
                     "JOIN miembros m ON p.id_miembro_fk = m.id_miembro " +
                     "JOIN planes pl ON p.id_plan_fk = pl.id_plan " +
                     "JOIN usuarios u ON p.id_usuario_fk = u.id_usuario " +
                     "WHERE DATE(p.fecha_pago) BETWEEN ? AND ? " +
                     "ORDER BY p.fecha_pago DESC";
        
        try {
            con = cn.getConexion();
            ps = con.prepareStatement(sql);
            ps.setDate(1, fechaInicio);
            ps.setDate(2, fechaFin);
            rs = ps.executeQuery();
            
            while(rs.next()) {
                Object[] fila = new Object[6];
                fila[0] = rs.getInt("id_pago");
                fila[1] = rs.getTimestamp("fecha_pago");
                fila[2] = rs.getString("miembro");
                fila[3] = rs.getString("nombre_plan");
                fila[4] = rs.getDouble("monto_pagado");
                fila[5] = rs.getString("cajero");
                modelo.addRow(fila);
            }
        } catch (SQLException e) {
            System.err.println("Error en reporte de ingresos: " + e);
        }
        return modelo;
    }
}
