package Gym;


import Gym.MiembroDAO;
import Gym.PlanDAO;
import Gym.UsuarioDAO;
import Gym.PagoDAO;
import Gym.Usuario;
import Gym.Plan;
import Gym.Miembro;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;
import java.util.List;
import java.sql.Date;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.DecimalFormat; 
import java.time.format.DateTimeParseException; 

import com.itextpdf.text.BaseColor;//PDF
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.awt.Desktop;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class Admin extends javax.swing.JFrame {

    private Usuario admin;
    private UsuarioDAO usuarioDAO;
    private PlanDAO planDAO;
    private MiembroDAO miembroDAO;
    private PagoDAO pagoDAO;
    private DecimalFormat df = new DecimalFormat("#,##0.00");
    
    public Admin(Usuario user) {
        initComponents(); 
        
        this.setLocationRelativeTo(null);
        this.admin = user;
        this.setTitle("Panel de Administrador - " + this.admin.getNombre());
        
        this.usuarioDAO = new UsuarioDAO();
        this.planDAO = new PlanDAO();
        this.miembroDAO = new MiembroDAO();
        this.pagoDAO = new PagoDAO();

        cargarTablaPlanes();
        cargarTablaUsuarios();
        cargarTablaMiembros();                                      
        
        tblPlanes.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                tblPlanesMouseClicked(e);
            }
        });
        
        tblUsuarios.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                tblUsuariosMouseClicked(e);
            }
        });
        
        tblMiembros.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                tblMiembrosMouseClicked(e);
            }
        });
    }
    
    private void cargarTablaPlanes() {
        List<Plan> planes = planDAO.listarPlanes();
        DefaultTableModel modelo = (DefaultTableModel) tblPlanes.getModel();
        modelo.setRowCount(0); 
        
        for (Plan plan : planes) {
            Object[] fila = new Object[4];
            fila[0] = plan.getId_plan();
            fila[1] = plan.getNombre_plan();
            fila[2] = plan.getDuracion_dias();
            fila[3] = plan.getPrecio();
            modelo.addRow(fila);
        }
    }    
    
    private void tblPlanesMouseClicked(MouseEvent e) {
        int fila = tblPlanes.getSelectedRow();
        if (fila >= 0) {
            txtPlanId.setText(tblPlanes.getValueAt(fila, 0).toString());
            txtPlanNombre.setText(tblPlanes.getValueAt(fila, 1).toString());
            txtPlanDuracion.setText(tblPlanes.getValueAt(fila, 2).toString());
            txtPlanPrecio.setText(tblPlanes.getValueAt(fila, 3).toString());
        }
    }   

    private void cargarTablaUsuarios() {
        DefaultTableModel modelo = usuarioDAO.listarUsuarios();
        tblUsuarios.setModel(modelo);
    }    
    
    private void tblUsuariosMouseClicked(MouseEvent e) {
        int fila = tblUsuarios.getSelectedRow();
        if (fila >= 0) {
            txtUsuarioId.setText(tblUsuarios.getValueAt(fila, 0).toString());
            txtUsuarioUsername.setText(tblUsuarios.getValueAt(fila, 1).toString());
            txtUsuarioNombre.setText(tblUsuarios.getValueAt(fila, 2).toString());
            cmbUsuarioRol.setSelectedItem(tblUsuarios.getValueAt(fila, 3).toString());
            txtUsuarioPassword.setText(""); // La contraseña no se debe mostrar
        }
    }              
    
    private void cargarTablaMiembros() {
        DefaultTableModel modelo = (DefaultTableModel) tblMiembros.getModel();
        modelo.setRowCount(0); 

        DefaultTableModel vencidos = miembroDAO.listarMiembrosVencidos();
        for (int i = 0; i < vencidos.getRowCount(); i++) {
            modelo.addRow(new Object[]{
                vencidos.getValueAt(i, 0), 
                vencidos.getValueAt(i, 1), 
                vencidos.getValueAt(i, 2), 
                vencidos.getValueAt(i, 3), 
                vencidos.getValueAt(i, 4), 
                vencidos.getValueAt(i, 6)  
            });
        }
        
        DefaultTableModel activos = miembroDAO.listarMiembrosActivos();
         for (int i = 0; i < activos.getRowCount(); i++) {
            modelo.addRow(new Object[]{
                activos.getValueAt(i, 0), 
                activos.getValueAt(i, 1),
                activos.getValueAt(i, 2), 
                activos.getValueAt(i, 3), 
                activos.getValueAt(i, 4), 
                activos.getValueAt(i, 6)  
            });
        }
    }
    
    private void tblMiembrosMouseClicked(MouseEvent e) {
        int fila = tblMiembros.getSelectedRow();
        if (fila >= 0) {
            txtMiembroId.setText(tblMiembros.getValueAt(fila, 0).toString());
            txtMiembroNombre.setText(tblMiembros.getValueAt(fila, 1).toString());
            txtMiembroApellido.setText(tblMiembros.getValueAt(fila, 2).toString());
            txtMiembroTelefono.setText(tblMiembros.getValueAt(fila, 3).toString());
            
            Object email = tblMiembros.getValueAt(fila, 4);
            txtMiembroEmail.setText(email != null ? email.toString() : "");
            
            Object fin = tblMiembros.getValueAt(fila, 5);
            txtMiembroFin.setText(fin != null ? fin.toString() : "");
        }
    }          
        
    public Admin() {
        initComponents();
        this.setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        panelGestionPlanes = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtPlanId = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtPlanNombre = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtPlanDuracion = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtPlanPrecio = new javax.swing.JTextField();
        btnPlanAgregar = new javax.swing.JButton();
        btnPlanActualizar = new javax.swing.JButton();
        btnPlanEliminar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPlanes = new javax.swing.JTable();
        btnPlanLimpiar = new javax.swing.JButton();
        panelGestionUsuarios = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblUsuarios = new javax.swing.JTable();
        jLabel5 = new javax.swing.JLabel();
        txtUsuarioId = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtUsuarioUsername = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txtUsuarioNombre = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtUsuarioPassword = new javax.swing.JPasswordField();
        jLabel9 = new javax.swing.JLabel();
        cmbUsuarioRol = new javax.swing.JComboBox<>();
        btnUsuarioAgregar = new javax.swing.JButton();
        btnUsuarioActualizar = new javax.swing.JButton();
        btnUsuarioEliminar = new javax.swing.JButton();
        btnUsuarioLimpiar = new javax.swing.JButton();
        panelGestionMiembros = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblMiembros = new javax.swing.JTable();
        jLabel10 = new javax.swing.JLabel();
        txtMiembroId = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        txtMiembroNombre = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        txtMiembroApellido = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        txtMiembroTelefono = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        txtMiembroEmail = new javax.swing.JTextField();
        btnMiembroAgregar = new javax.swing.JButton();
        btnMiembroActualizar = new javax.swing.JButton();
        btnMiembroEliminar = new javax.swing.JButton();
        btnMiembroLimpiar = new javax.swing.JButton();
        jLabel15 = new javax.swing.JLabel();
        txtMiembroFin = new javax.swing.JTextField();
        panelReportes = new javax.swing.JPanel();
        jTabbedPane2 = new javax.swing.JTabbedPane();
        panelReporteIngresos = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        txtFechaInicio = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        txtFechaFin = new javax.swing.JTextField();
        btnGenerarReporte = new javax.swing.JButton();
        jScrollPane4 = new javax.swing.JScrollPane();
        tblReporteIngresos = new javax.swing.JTable();
        lblTotalIngresos = new javax.swing.JLabel();
        btnPDF = new javax.swing.JButton();
        panelReporteActivos = new javax.swing.JPanel();
        jScrollPane5 = new javax.swing.JScrollPane();
        tblMiembrosActivos = new javax.swing.JTable();
        btnRefrescarActivos = new javax.swing.JButton();
        panelReporteVencidos = new javax.swing.JPanel();
        jScrollPane6 = new javax.swing.JScrollPane();
        tblMiembrosVencidos = new javax.swing.JTable();
        btnRefrescarVencidos = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        btnPDFgeneral = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jTabbedPane1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel1.setText("ID Plan:");

        txtPlanId.setEditable(false);

        jLabel2.setText("Nombre del Plan:");

        jLabel3.setText("Duración (días):");

        jLabel4.setText("Precio ($):");

        btnPlanAgregar.setText("Agregar");
        btnPlanAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPlanAgregarActionPerformed(evt);
            }
        });

        btnPlanActualizar.setText("Actualizar");
        btnPlanActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPlanActualizarActionPerformed(evt);
            }
        });

        btnPlanEliminar.setText("Eliminar");
        btnPlanEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPlanEliminarActionPerformed(evt);
            }
        });

        tblPlanes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nombre", "Duración (días)", "Precio"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblPlanes);

        btnPlanLimpiar.setText("Limpiar");
        btnPlanLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPlanLimpiarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelGestionPlanesLayout = new javax.swing.GroupLayout(panelGestionPlanes);
        panelGestionPlanes.setLayout(panelGestionPlanesLayout);
        panelGestionPlanesLayout.setHorizontalGroup(
            panelGestionPlanesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelGestionPlanesLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelGestionPlanesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel1)
                    .addComponent(txtPlanId)
                    .addComponent(jLabel2)
                    .addComponent(txtPlanNombre)
                    .addComponent(jLabel3)
                    .addComponent(txtPlanDuracion)
                    .addComponent(jLabel4)
                    .addComponent(txtPlanPrecio)
                    .addGroup(panelGestionPlanesLayout.createSequentialGroup()
                        .addGroup(panelGestionPlanesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnPlanAgregar, javax.swing.GroupLayout.DEFAULT_SIZE, 90, Short.MAX_VALUE)
                            .addComponent(btnPlanEliminar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 28, Short.MAX_VALUE)
                        .addGroup(panelGestionPlanesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnPlanActualizar, javax.swing.GroupLayout.DEFAULT_SIZE, 90, Short.MAX_VALUE)
                            .addComponent(btnPlanLimpiar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1)
                .addContainerGap())
        );
        panelGestionPlanesLayout.setVerticalGroup(
            panelGestionPlanesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelGestionPlanesLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(panelGestionPlanesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 377, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panelGestionPlanesLayout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtPlanId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtPlanNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtPlanDuracion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtPlanPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(28, 28, 28)
                        .addGroup(panelGestionPlanesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnPlanAgregar)
                            .addComponent(btnPlanActualizar))
                        .addGap(18, 18, 18)
                        .addGroup(panelGestionPlanesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnPlanEliminar)
                            .addComponent(btnPlanLimpiar))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Gestión de Planes", panelGestionPlanes);

        tblUsuarios.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Username", "Nombre", "Rol"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(tblUsuarios);

        jLabel5.setText("ID Usuario:");

        txtUsuarioId.setEditable(false);

        jLabel6.setText("Username:");

        jLabel7.setText("Nombre Completo:");

        jLabel8.setText("Password:");

        jLabel9.setText("Rol:");

        cmbUsuarioRol.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Admin", "Cajero" }));

        btnUsuarioAgregar.setText("Agregar");
        btnUsuarioAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUsuarioAgregarActionPerformed(evt);
            }
        });

        btnUsuarioActualizar.setText("Actualizar");
        btnUsuarioActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUsuarioActualizarActionPerformed(evt);
            }
        });

        btnUsuarioEliminar.setText("Eliminar");
        btnUsuarioEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUsuarioEliminarActionPerformed(evt);
            }
        });

        btnUsuarioLimpiar.setText("Limpiar");
        btnUsuarioLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUsuarioLimpiarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelGestionUsuariosLayout = new javax.swing.GroupLayout(panelGestionUsuarios);
        panelGestionUsuarios.setLayout(panelGestionUsuariosLayout);
        panelGestionUsuariosLayout.setHorizontalGroup(
            panelGestionUsuariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelGestionUsuariosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelGestionUsuariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5)
                    .addComponent(txtUsuarioId, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6)
                    .addComponent(txtUsuarioUsername, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7)
                    .addComponent(txtUsuarioNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8)
                    .addComponent(txtUsuarioPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9)
                    .addComponent(cmbUsuarioRol, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panelGestionUsuariosLayout.createSequentialGroup()
                        .addGroup(panelGestionUsuariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnUsuarioAgregar, javax.swing.GroupLayout.DEFAULT_SIZE, 90, Short.MAX_VALUE)
                            .addComponent(btnUsuarioEliminar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(28, 28, 28)
                        .addGroup(panelGestionUsuariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnUsuarioActualizar, javax.swing.GroupLayout.DEFAULT_SIZE, 90, Short.MAX_VALUE)
                            .addComponent(btnUsuarioLimpiar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane2)
                .addContainerGap())
        );
        panelGestionUsuariosLayout.setVerticalGroup(
            panelGestionUsuariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelGestionUsuariosLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(panelGestionUsuariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 377, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panelGestionUsuariosLayout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtUsuarioId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtUsuarioUsername, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtUsuarioNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtUsuarioPassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cmbUsuarioRol, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(panelGestionUsuariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnUsuarioAgregar)
                            .addComponent(btnUsuarioActualizar))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(panelGestionUsuariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnUsuarioEliminar)
                            .addComponent(btnUsuarioLimpiar))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Gestión de Empleados", panelGestionUsuarios);

        tblMiembros.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nombre", "Apellido", "Teléfono", "Email", "Fin Membresía"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane3.setViewportView(tblMiembros);

        jLabel10.setText("ID Miembro:");

        txtMiembroId.setEditable(false);

        jLabel11.setText("Nombre:");

        jLabel12.setText("Apellido:");

        jLabel13.setText("Teléfono:");

        jLabel14.setText("Email:");

        btnMiembroAgregar.setText("Agregar");
        btnMiembroAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMiembroAgregarActionPerformed(evt);
            }
        });

        btnMiembroActualizar.setText("Actualizar");
        btnMiembroActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMiembroActualizarActionPerformed(evt);
            }
        });

        btnMiembroEliminar.setText("Eliminar");
        btnMiembroEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMiembroEliminarActionPerformed(evt);
            }
        });

        btnMiembroLimpiar.setText("Limpiar");
        btnMiembroLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMiembroLimpiarActionPerformed(evt);
            }
        });

        jLabel15.setText("Fin Membresía (YYYY-MM-DD):");

        javax.swing.GroupLayout panelGestionMiembrosLayout = new javax.swing.GroupLayout(panelGestionMiembros);
        panelGestionMiembros.setLayout(panelGestionMiembrosLayout);
        panelGestionMiembrosLayout.setHorizontalGroup(
            panelGestionMiembrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelGestionMiembrosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelGestionMiembrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel10)
                    .addComponent(txtMiembroId, javax.swing.GroupLayout.DEFAULT_SIZE, 208, Short.MAX_VALUE)
                    .addComponent(jLabel11)
                    .addComponent(txtMiembroNombre)
                    .addComponent(jLabel12)
                    .addComponent(txtMiembroApellido)
                    .addComponent(jLabel13)
                    .addComponent(txtMiembroTelefono)
                    .addComponent(jLabel14)
                    .addComponent(txtMiembroEmail)
                    .addGroup(panelGestionMiembrosLayout.createSequentialGroup()
                        .addGroup(panelGestionMiembrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnMiembroAgregar, javax.swing.GroupLayout.DEFAULT_SIZE, 90, Short.MAX_VALUE)
                            .addComponent(btnMiembroEliminar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(28, 28, 28)
                        .addGroup(panelGestionMiembrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnMiembroActualizar, javax.swing.GroupLayout.DEFAULT_SIZE, 90, Short.MAX_VALUE)
                            .addComponent(btnMiembroLimpiar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addComponent(jLabel15)
                    .addComponent(txtMiembroFin))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 554, Short.MAX_VALUE))
        );
        panelGestionMiembrosLayout.setVerticalGroup(
            panelGestionMiembrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelGestionMiembrosLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(panelGestionMiembrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 377, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panelGestionMiembrosLayout.createSequentialGroup()
                        .addComponent(jLabel10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtMiembroId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel11)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtMiembroNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel12)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtMiembroApellido, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel13)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtMiembroTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel14)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtMiembroEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel15)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtMiembroFin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(panelGestionMiembrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnMiembroAgregar)
                            .addComponent(btnMiembroActualizar))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(panelGestionMiembrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnMiembroEliminar)
                            .addComponent(btnMiembroLimpiar))))
                .addContainerGap(21, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Gestión de Miembros", panelGestionMiembros);

        jLabel16.setText("Desde (YYYY-MM-DD):");

        jLabel17.setText("Hasta (YYYY-MM-DD):");

        btnGenerarReporte.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnGenerarReporte.setText("Generar Reporte");
        btnGenerarReporte.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGenerarReporteActionPerformed(evt);
            }
        });

        tblReporteIngresos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID Pago", "Fecha", "Miembro", "Plan", "Monto", "Cajero"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane4.setViewportView(tblReporteIngresos);

        lblTotalIngresos.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTotalIngresos.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblTotalIngresos.setText("Total: $0.00");

        btnPDF.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        btnPDF.setText("Generar PDF");
        btnPDF.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPDFActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelReporteIngresosLayout = new javax.swing.GroupLayout(panelReporteIngresos);
        panelReporteIngresos.setLayout(panelReporteIngresosLayout);
        panelReporteIngresosLayout.setHorizontalGroup(
            panelReporteIngresosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelReporteIngresosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelReporteIngresosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane4)
                    .addGroup(panelReporteIngresosLayout.createSequentialGroup()
                        .addComponent(jLabel16)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtFechaInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel17)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtFechaFin, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnGenerarReporte)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnPDF)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 9, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelReporteIngresosLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(lblTotalIngresos, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        panelReporteIngresosLayout.setVerticalGroup(
            panelReporteIngresosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelReporteIngresosLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(panelReporteIngresosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel16)
                    .addComponent(txtFechaInicio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel17)
                    .addComponent(txtFechaFin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnGenerarReporte)
                    .addComponent(btnPDF))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTotalIngresos)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jTabbedPane2.addTab("Ingresos", panelReporteIngresos);

        tblMiembrosActivos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nombre", "Apellido", "Teléfono", "Email", "Fin Membresía"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane5.setViewportView(tblMiembrosActivos);

        btnRefrescarActivos.setText("Refrescar Lista");
        btnRefrescarActivos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefrescarActivosActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelReporteActivosLayout = new javax.swing.GroupLayout(panelReporteActivos);
        panelReporteActivos.setLayout(panelReporteActivosLayout);
        panelReporteActivosLayout.setHorizontalGroup(
            panelReporteActivosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelReporteActivosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelReporteActivosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane5, javax.swing.GroupLayout.DEFAULT_SIZE, 768, Short.MAX_VALUE)
                    .addGroup(panelReporteActivosLayout.createSequentialGroup()
                        .addComponent(btnRefrescarActivos)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        panelReporteActivosLayout.setVerticalGroup(
            panelReporteActivosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelReporteActivosLayout.createSequentialGroup()
                .addContainerGap(28, Short.MAX_VALUE)
                .addComponent(btnRefrescarActivos)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 309, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jTabbedPane2.addTab("Miembros Activos", panelReporteActivos);

        tblMiembrosVencidos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nombre", "Apellido", "Teléfono", "Email", "Fin Membresía"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane6.setViewportView(tblMiembrosVencidos);

        btnRefrescarVencidos.setText("Refrescar Lista");
        btnRefrescarVencidos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefrescarVencidosActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelReporteVencidosLayout = new javax.swing.GroupLayout(panelReporteVencidos);
        panelReporteVencidos.setLayout(panelReporteVencidosLayout);
        panelReporteVencidosLayout.setHorizontalGroup(
            panelReporteVencidosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelReporteVencidosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelReporteVencidosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane6, javax.swing.GroupLayout.DEFAULT_SIZE, 768, Short.MAX_VALUE)
                    .addGroup(panelReporteVencidosLayout.createSequentialGroup()
                        .addComponent(btnRefrescarVencidos)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        panelReporteVencidosLayout.setVerticalGroup(
            panelReporteVencidosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelReporteVencidosLayout.createSequentialGroup()
                .addContainerGap(28, Short.MAX_VALUE)
                .addComponent(btnRefrescarVencidos)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, 309, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jTabbedPane2.addTab("Miembros Vencidos", panelReporteVencidos);

        javax.swing.GroupLayout panelReportesLayout = new javax.swing.GroupLayout(panelReportes);
        panelReportes.setLayout(panelReportesLayout);
        panelReportesLayout.setHorizontalGroup(
            panelReportesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane2)
        );
        panelReportesLayout.setVerticalGroup(
            panelReportesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane2)
        );

        jTabbedPane1.addTab("Reportes", panelReportes);

        jButton1.setBackground(new java.awt.Color(255, 0, 0));
        jButton1.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jButton1.setText("Salir");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        btnPDFgeneral.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        btnPDFgeneral.setText("PDF general");
        btnPDFgeneral.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPDFgeneralActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnPDFgeneral)
                .addGap(36, 36, 36)
                .addComponent(jButton1)
                .addGap(14, 14, 14))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 780, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(9, 9, 9)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1)
                    .addComponent(btnPDFgeneral))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 448, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        LoginPrincipal menu = new LoginPrincipal();
        menu.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void btnPlanLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPlanLimpiarActionPerformed
        // TODO add your handling code here:
        txtPlanId.setText("");
        txtPlanNombre.setText("");
        txtPlanDuracion.setText("");
        txtPlanPrecio.setText("");
    }//GEN-LAST:event_btnPlanLimpiarActionPerformed

    private void btnPlanEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPlanEliminarActionPerformed
        // TODO add your handling code here:
        if (txtPlanId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un plan de la tabla", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int id = Integer.parseInt(txtPlanId.getText());
        int confirm = JOptionPane.showConfirmDialog(this, "¿Está seguro de eliminar el plan ID: " + id + "?", "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (planDAO.eliminarPlan(id)) {
                JOptionPane.showMessageDialog(this, "Plan eliminado");
                cargarTablaPlanes();
            }
        }
    }//GEN-LAST:event_btnPlanEliminarActionPerformed

    private void btnPlanActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPlanActualizarActionPerformed
        // TODO add your handling code here:
        if (txtPlanId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un plan de la tabla.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (txtPlanNombre.getText().trim().isEmpty() || 
            txtPlanDuracion.getText().trim().isEmpty() || 
            txtPlanPrecio.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.", "Campos Vacíos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int id = Integer.parseInt(txtPlanId.getText());
            String nombre = txtPlanNombre.getText().trim();
            int duracion = Integer.parseInt(txtPlanDuracion.getText().trim());
            double precio = Double.parseDouble(txtPlanPrecio.getText().trim());

            if (duracion <= 0 || precio < 0) {
                JOptionPane.showMessageDialog(this, "Duración y Precio deben ser valores positivos.", "Error de Valor", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Plan plan = new Plan();
            plan.setId_plan(id);
            plan.setNombre_plan(nombre);
            plan.setDuracion_dias(duracion);
            plan.setPrecio(precio);

            if (planDAO.actualizarPlan(plan)) {
                JOptionPane.showMessageDialog(this, "Plan actualizado correctamente");
                cargarTablaPlanes();
                btnPlanLimpiarActionPerformed(null);
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Duración y Precio deben ser números válidos.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
        }
    
    }//GEN-LAST:event_btnPlanActualizarActionPerformed

    private void btnPlanAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPlanAgregarActionPerformed
        // TODO add your handling code here:
        if (txtPlanNombre.getText().trim().isEmpty() || 
            txtPlanDuracion.getText().trim().isEmpty() || 
            txtPlanPrecio.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe llenar todos los campos.", "Campos Vacíos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (txtPlanNombre.getText().matches(".*\\d.*")) {
            JOptionPane.showMessageDialog(this, "El Nombre del Plan no debe contener números.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
            txtPlanNombre.requestFocus();
            return;
        }

        try {
            String nombre = txtPlanNombre.getText().trim();
            int duracion = Integer.parseInt(txtPlanDuracion.getText().trim());
            double precio = Double.parseDouble(txtPlanPrecio.getText().trim());

            if (duracion <= 0 || precio < 0) {
                JOptionPane.showMessageDialog(this, "Duración y Precio deben ser valores positivos.", "Error de Valor", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Plan plan = new Plan();
            plan.setNombre_plan(nombre);
            plan.setDuracion_dias(duracion);
            plan.setPrecio(precio);

            if (planDAO.agregarPlan(plan)) {
                JOptionPane.showMessageDialog(this, "Plan agregado correctamente");
                cargarTablaPlanes();

            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Duración y Precio deben ser números válidos.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnPlanAgregarActionPerformed

    private void btnUsuarioAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUsuarioAgregarActionPerformed
        // TODO add your handling code here:
        String username = txtUsuarioUsername.getText().trim();
        String nombre = txtUsuarioNombre.getText().trim();
        String password = new String(txtUsuarioPassword.getPassword()).trim();
        String rol = cmbUsuarioRol.getSelectedItem().toString();

        if (username.isEmpty() || nombre.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe llenar todos los campos (Username, Nombre, Password).", "Campos Vacíos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (nombre.matches(".*\\d.*")) {
            JOptionPane.showMessageDialog(this, "El Nombre Completo no puede contener números.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
            txtUsuarioNombre.requestFocus();
            return;
        }

        Usuario user = new Usuario();
        user.setUsername(username);
        user.setNombre(nombre);
        user.setPassword(password);
        user.setRol(rol);

        if (usuarioDAO.agregarUsuario(user)) {
            JOptionPane.showMessageDialog(this, "Usuario agregado correctamente");
            cargarTablaUsuarios();
        }
    }//GEN-LAST:event_btnUsuarioAgregarActionPerformed

    private void btnUsuarioActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUsuarioActualizarActionPerformed
        // TODO add your handling code here:
        if (txtUsuarioId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un usuario de la tabla.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String username = txtUsuarioUsername.getText().trim();
        String nombre = txtUsuarioNombre.getText().trim();
        String password = new String(txtUsuarioPassword.getPassword()).trim(); 
        String rol = cmbUsuarioRol.getSelectedItem().toString();

        if (username.isEmpty() || nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username y Nombre no pueden estar vacíos.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (nombre.matches(".*\\d.*")) {
            JOptionPane.showMessageDialog(this, "El Nombre Completo no puede contener números.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
            txtUsuarioNombre.requestFocus();
            return;
        }

        Usuario user = new Usuario();
        user.setId_usuario(Integer.parseInt(txtUsuarioId.getText()));
        user.setUsername(username);
        user.setNombre(nombre);
        user.setRol(rol);
        user.setPassword(password); 

        if (usuarioDAO.actualizarUsuario(user)) {
            JOptionPane.showMessageDialog(this, "Usuario actualizado correctamente");
            cargarTablaUsuarios();
        }
    }//GEN-LAST:event_btnUsuarioActualizarActionPerformed

    private void btnUsuarioEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUsuarioEliminarActionPerformed
        // TODO add your handling code here:
        if (txtUsuarioId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un usuario de la tabla", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int id = Integer.parseInt(txtUsuarioId.getText());
        int confirm = JOptionPane.showConfirmDialog(this, "¿Está seguro de eliminar el usuario ID: " + id + "?", "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (usuarioDAO.eliminarUsuario(id)) {
                JOptionPane.showMessageDialog(this, "Usuario eliminado");
                cargarTablaUsuarios();
            }
        }
    }//GEN-LAST:event_btnUsuarioEliminarActionPerformed

    private void btnUsuarioLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUsuarioLimpiarActionPerformed
        // TODO add your handling code here:
        txtUsuarioId.setText("");
        txtUsuarioUsername.setText("");
        txtUsuarioNombre.setText("");
        txtUsuarioPassword.setText("");
        cmbUsuarioRol.setSelectedIndex(0); 
        
    }//GEN-LAST:event_btnUsuarioLimpiarActionPerformed

    private void btnMiembroAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMiembroAgregarActionPerformed
        // TODO add your handling code here:
        if (txtMiembroNombre.getText().trim().isEmpty() || 
            txtMiembroApellido.getText().trim().isEmpty() || 
            txtMiembroTelefono.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nombre, Apellido y Teléfono son obligatorios.", "Campos Vacíos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (txtMiembroNombre.getText().matches(".*\\d.*")) {
            JOptionPane.showMessageDialog(this, "El Nombre no puede contener números.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
            txtMiembroNombre.requestFocus();
            return;
        }
        
        if (txtMiembroApellido.getText().matches(".*\\d.*")) {
            JOptionPane.showMessageDialog(this, "El Apellido no puede contener números.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
            txtMiembroApellido.requestFocus();
            return;
        }

        if (!txtMiembroTelefono.getText().trim().matches("\\d+")) {
             JOptionPane.showMessageDialog(this, "El Teléfono debe contener solo números.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
             txtMiembroTelefono.requestFocus();
             return;
        }

        Miembro miembro = new Miembro();
        miembro.setNombre(txtMiembroNombre.getText().trim());
        miembro.setApellido(txtMiembroApellido.getText().trim());
        miembro.setTelefono(txtMiembroTelefono.getText().trim());
        miembro.setEmail(txtMiembroEmail.getText().trim());

        if (miembroDAO.agregarMiembro(miembro)) {
            JOptionPane.showMessageDialog(this, "Miembro agregado correctamente");
            cargarTablaMiembros();
        }
    
    }//GEN-LAST:event_btnMiembroAgregarActionPerformed

    private void btnMiembroActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMiembroActualizarActionPerformed
        // TODO add your handling code here:
        if (txtMiembroId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un miembro de la tabla.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (txtMiembroNombre.getText().trim().isEmpty() || 
            txtMiembroApellido.getText().trim().isEmpty() || 
            txtMiembroTelefono.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nombre, Apellido y Teléfono son obligatorios.", "Campos Vacíos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (txtMiembroNombre.getText().matches(".*\\d.*")) {
            JOptionPane.showMessageDialog(this, "El Nombre no puede contener números.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
            txtMiembroNombre.requestFocus();
            return;
        }
        if (txtMiembroApellido.getText().matches(".*\\d.*")) {
            JOptionPane.showMessageDialog(this, "El Apellido no puede contener números.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
            txtMiembroApellido.requestFocus();
            return;
        }

        if (!txtMiembroTelefono.getText().trim().matches("\\d+")) {
             JOptionPane.showMessageDialog(this, "El Teléfono debe contener solo números.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
             txtMiembroTelefono.requestFocus();
             return;
        }

        try {
            Miembro miembro = new Miembro();
            miembro.setId_miembro(Integer.parseInt(txtMiembroId.getText()));
            miembro.setNombre(txtMiembroNombre.getText().trim());
            miembro.setApellido(txtMiembroApellido.getText().trim());
            miembro.setTelefono(txtMiembroTelefono.getText().trim());
            miembro.setEmail(txtMiembroEmail.getText().trim());

            String fechaFinStr = txtMiembroFin.getText().trim();
            if (fechaFinStr.isEmpty() || fechaFinStr.equalsIgnoreCase("null")) {
                miembro.setFecha_fin_membresia(null);
            } else {
                miembro.setFecha_fin_membresia(Date.valueOf(fechaFinStr)); 
            }

            if (miembroDAO.actualizarMiembro(miembro)) {
                JOptionPane.showMessageDialog(this, "Miembro actualizado correctamente");
                cargarTablaMiembros();
                btnMiembroLimpiarActionPerformed(null);
            }

        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, "Formato de fecha incorrecto. Use YYYY-MM-DD o déjelo vacío.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnMiembroActualizarActionPerformed

    private void btnMiembroEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMiembroEliminarActionPerformed
        // TODO add your handling code here:
         if (txtMiembroId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un miembro de la tabla", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int id = Integer.parseInt(txtMiembroId.getText());
        int confirm = JOptionPane.showConfirmDialog(this, "ATENCIÓN: Eliminar un miembro borrará también sus pagos y asistencias.\n¿Está seguro de eliminar al miembro ID: " + id + "?", "Confirmar Eliminación", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (miembroDAO.eliminarMiembro(id)) {
                JOptionPane.showMessageDialog(this, "Miembro eliminado");
                cargarTablaMiembros();
            }
        }
    }//GEN-LAST:event_btnMiembroEliminarActionPerformed

    private void btnMiembroLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMiembroLimpiarActionPerformed
        // TODO add your handling code here:           
        txtMiembroId.setText("");
        txtMiembroNombre.setText("");
        txtMiembroApellido.setText("");
        txtMiembroTelefono.setText("");
        txtMiembroEmail.setText("");
        txtMiembroFin.setText("");
    }//GEN-LAST:event_btnMiembroLimpiarActionPerformed

    private void btnGenerarReporteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerarReporteActionPerformed
        // TODO add your handling code here:
        String inicioStr = txtFechaInicio.getText();
        String finStr = txtFechaFin.getText();
        
        if (inicioStr.isEmpty() || finStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe ingresar ambas fechas", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            Date fechaInicio = Date.valueOf(inicioStr);
            Date fechaFin = Date.valueOf(finStr);
            
            DefaultTableModel modelo = pagoDAO.reporteIngresos(fechaInicio, fechaFin);
            tblReporteIngresos.setModel(modelo);
            
            double total = 0;
            for (int i = 0; i < modelo.getRowCount(); i++) {
                total += (Double) modelo.getValueAt(i, 4);
            }
            lblTotalIngresos.setText("Total: $" + df.format(total));
            
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, "Formato de fecha incorrecto. Use YYYY-MM-DD", "Error de Formato", JOptionPane.ERROR_MESSAGE);
        }
    
    }//GEN-LAST:event_btnGenerarReporteActionPerformed

    private void btnRefrescarActivosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefrescarActivosActionPerformed
        // TODO add your handling code here:
        DefaultTableModel modelo = miembroDAO.listarMiembrosActivos();
        tblMiembrosActivos.setModel(modelo);
        JOptionPane.showMessageDialog(this, "Reporte de Miembros Activos actualizado");
        
    }//GEN-LAST:event_btnRefrescarActivosActionPerformed

    private void btnRefrescarVencidosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefrescarVencidosActionPerformed
        // TODO add your handling code here:                
        DefaultTableModel modelo = miembroDAO.listarMiembrosVencidos();
        tblMiembrosVencidos.setModel(modelo);
        JOptionPane.showMessageDialog(this, "Reporte de Miembros Vencidos actualizado");
    }//GEN-LAST:event_btnRefrescarVencidosActionPerformed

    private void btnPDFActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPDFActionPerformed
        // TODO add your handling code here:
        if (tblReporteIngresos.getRowCount() == 0) {
        JOptionPane.showMessageDialog(this, "No hay datos en la tabla para generar el reporte.", "Tabla Vacía", JOptionPane.WARNING_MESSAGE);
        return;
    }

    Document documento = new Document();

    try {
        String ruta = System.getProperty("user.home");
        File file = new File(ruta + "/Downloads/Reporte_Ingresos_Gym.pdf");
        
        PdfWriter.getInstance(documento, new FileOutputStream(file));
        
        documento.open();
        
        Paragraph titulo = new Paragraph();
        titulo.add(new Phrase("Reporte de Ingresos - Gym Control", new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD)));
        titulo.setAlignment(Element.ALIGN_CENTER);
        titulo.add(new Phrase("\n"));
        titulo.add(new Phrase("Rango: " + txtFechaInicio.getText() + " al " + txtFechaFin.getText(), new Font(Font.FontFamily.HELVETICA, 12)));
        titulo.add(new Phrase("\n\n"));
        documento.add(titulo);
        
        PdfPTable tabla = new PdfPTable(6);
        tabla.setWidthPercentage(100);
        tabla.setWidths(new float[]{10f, 20f, 25f, 20f, 10f, 15f}); 

        String[] headers = {"ID", "Fecha", "Miembro", "Plan", "Monto", "Cajero"};
        for (String header : headers) {
            PdfPCell cell = new PdfPCell(new Phrase(header, new Font(Font.FontFamily.HELVETICA, 10, Font.BOLD)));
            cell.setHorizontalAlignment(Element.ALIGN_CENTER);
            cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
            tabla.addCell(cell);
        }
        
        for (int i = 0; i < tblReporteIngresos.getRowCount(); i++) {
            String id = tblReporteIngresos.getValueAt(i, 0) != null ? tblReporteIngresos.getValueAt(i, 0).toString() : "";
            String fecha = tblReporteIngresos.getValueAt(i, 1) != null ? tblReporteIngresos.getValueAt(i, 1).toString() : "";
            String miembro = tblReporteIngresos.getValueAt(i, 2) != null ? tblReporteIngresos.getValueAt(i, 2).toString() : "";
            String plan = tblReporteIngresos.getValueAt(i, 3) != null ? tblReporteIngresos.getValueAt(i, 3).toString() : "";
            String monto = tblReporteIngresos.getValueAt(i, 4) != null ? tblReporteIngresos.getValueAt(i, 4).toString() : "";
            String cajero = tblReporteIngresos.getValueAt(i, 5) != null ? tblReporteIngresos.getValueAt(i, 5).toString() : "";

            Font fontCelda = new Font(Font.FontFamily.HELVETICA, 9);
            tabla.addCell(new Phrase(id, fontCelda));
            tabla.addCell(new Phrase(fecha, fontCelda));
            tabla.addCell(new Phrase(miembro, fontCelda));
            tabla.addCell(new Phrase(plan, fontCelda));
            tabla.addCell(new Phrase("$" + monto, fontCelda));
            tabla.addCell(new Phrase(cajero, fontCelda));
        }
        
        documento.add(tabla);
        
        Paragraph totalFinal = new Paragraph();
        totalFinal.add(new Phrase("\n" + lblTotalIngresos.getText(), new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD)));
        totalFinal.setAlignment(Element.ALIGN_RIGHT);
        documento.add(totalFinal);

        documento.close();
        
        JOptionPane.showMessageDialog(this, "Reporte generado exitosamente en:\n" + file.getAbsolutePath());
        
        try {
            Desktop.getDesktop().open(file);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "No se pudo abrir el archivo automáticamente.");
        }
        
    } catch (DocumentException | IOException e) {
        System.err.println("Error PDF: " + e);
        JOptionPane.showMessageDialog(this, "Error al generar PDF: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_btnPDFActionPerformed

    private void btnPDFgeneralActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPDFgeneralActionPerformed
        // TODO add your handling code here:
        String ruta = System.getProperty("user.home");
    File file = new File(ruta + "/Downloads/Reporte_General_Gym.pdf");
    
    Document documento = new Document();

    try {
        PdfWriter.getInstance(documento, new FileOutputStream(file));
        documento.open();

        Paragraph titulo = new Paragraph();
        titulo.add(new Phrase("Reporte General del Estado del Gimnasio", new Font(Font.FontFamily.HELVETICA, 20, Font.BOLD)));
        titulo.setAlignment(Element.ALIGN_CENTER);
        titulo.add(new Phrase("\nGenerado el: " + new java.util.Date().toString(), new Font(Font.FontFamily.HELVETICA, 10)));
        titulo.add(new Phrase("\n\n"));
        documento.add(titulo);

        Paragraph tituloActivos = new Paragraph("1. Listado de Miembros Activos", new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD));
        tituloActivos.setSpacingAfter(10);
        documento.add(tituloActivos);

        DefaultTableModel modeloActivos = miembroDAO.listarMiembrosActivos();
        
        if (modeloActivos.getRowCount() > 0) {
            PdfPTable tablaActivos = new PdfPTable(5); 
            tablaActivos.setWidthPercentage(100);
            tablaActivos.setWidths(new float[]{10f, 25f, 25f, 20f, 20f});

            String[] headersActivos = {"ID", "Nombre", "Apellido", "Teléfono", "Vence"};
            for (String h : headersActivos) {
                PdfPCell cell = new PdfPCell(new Phrase(h, new Font(Font.FontFamily.HELVETICA, 10, Font.BOLD)));
                cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
                tablaActivos.addCell(cell);
            }

            for (int i = 0; i < modeloActivos.getRowCount(); i++) {
                tablaActivos.addCell(new Phrase(modeloActivos.getValueAt(i, 0).toString(), new Font(Font.FontFamily.HELVETICA, 9))); // ID
                tablaActivos.addCell(new Phrase(modeloActivos.getValueAt(i, 1).toString(), new Font(Font.FontFamily.HELVETICA, 9))); // Nombre
                tablaActivos.addCell(new Phrase(modeloActivos.getValueAt(i, 2).toString(), new Font(Font.FontFamily.HELVETICA, 9))); // Apellido
                tablaActivos.addCell(new Phrase(modeloActivos.getValueAt(i, 3).toString(), new Font(Font.FontFamily.HELVETICA, 9))); // Teléfono
                
                Object fechaVence = modeloActivos.getValueAt(i, 6); 
                tablaActivos.addCell(new Phrase(fechaVence != null ? fechaVence.toString() : "N/A", new Font(Font.FontFamily.HELVETICA, 9)));
            }
            documento.add(tablaActivos);
        } else {
            documento.add(new Paragraph("No hay miembros activos registrados.", new Font(Font.FontFamily.HELVETICA, 10, Font.ITALIC)));
        }
        documento.add(new Phrase("\n")); 

        Paragraph tituloVencidos = new Paragraph("2. Listado de Miembros Vencidos / Inactivos", new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD));
        tituloVencidos.setSpacingAfter(10);
        documento.add(tituloVencidos);

        DefaultTableModel modeloVencidos = miembroDAO.listarMiembrosVencidos();

        if (modeloVencidos.getRowCount() > 0) {
            PdfPTable tablaVencidos = new PdfPTable(5);
            tablaVencidos.setWidthPercentage(100);
            tablaVencidos.setWidths(new float[]{10f, 25f, 25f, 20f, 20f});

            String[] headersVencidos = {"ID", "Nombre", "Apellido", "Teléfono", "Venció"};
            for (String h : headersVencidos) {
                PdfPCell cell = new PdfPCell(new Phrase(h, new Font(Font.FontFamily.HELVETICA, 10, Font.BOLD)));
                cell.setBackgroundColor(BaseColor.LIGHT_GRAY); 
                tablaVencidos.addCell(cell);
            }

            for (int i = 0; i < modeloVencidos.getRowCount(); i++) {
                tablaVencidos.addCell(new Phrase(modeloVencidos.getValueAt(i, 0).toString(), new Font(Font.FontFamily.HELVETICA, 9)));
                tablaVencidos.addCell(new Phrase(modeloVencidos.getValueAt(i, 1).toString(), new Font(Font.FontFamily.HELVETICA, 9)));
                tablaVencidos.addCell(new Phrase(modeloVencidos.getValueAt(i, 2).toString(), new Font(Font.FontFamily.HELVETICA, 9)));
                tablaVencidos.addCell(new Phrase(modeloVencidos.getValueAt(i, 3).toString(), new Font(Font.FontFamily.HELVETICA, 9)));
                
                Object fechaVence = modeloVencidos.getValueAt(i, 6);
                tablaVencidos.addCell(new Phrase(fechaVence != null ? fechaVence.toString() : "Sin Membresía", new Font(Font.FontFamily.HELVETICA, 9)));
            }
            documento.add(tablaVencidos);
        } else {
            documento.add(new Paragraph("No hay miembros vencidos registrados.", new Font(Font.FontFamily.HELVETICA, 10, Font.ITALIC)));
        }
        documento.add(new Phrase("\n")); 

        Paragraph tituloIngresos = new Paragraph("3. Histórico General de Ingresos", new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD));
        tituloIngresos.setSpacingAfter(10);
        documento.add(tituloIngresos);

        Date fechaInicioHist = Date.valueOf("2020-01-01"); 
        Date fechaFinHist = new Date(System.currentTimeMillis()); 

        DefaultTableModel modeloIngresos = pagoDAO.reporteIngresos(fechaInicioHist, fechaFinHist);
        double totalGeneral = 0;

        if (modeloIngresos.getRowCount() > 0) {
            PdfPTable tablaIngresos = new PdfPTable(5); 
            tablaIngresos.setWidthPercentage(100);
            tablaIngresos.setWidths(new float[]{20f, 30f, 20f, 15f, 15f});

            String[] headersIngresos = {"Fecha", "Miembro", "Plan", "Cajero", "Monto"};
            for (String h : headersIngresos) {
                PdfPCell cell = new PdfPCell(new Phrase(h, new Font(Font.FontFamily.HELVETICA, 10, Font.BOLD)));
                cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
                tablaIngresos.addCell(cell);
            }

            for (int i = 0; i < modeloIngresos.getRowCount(); i++) {
                String fecha = modeloIngresos.getValueAt(i, 1).toString();
                String miembro = modeloIngresos.getValueAt(i, 2).toString();
                String plan = modeloIngresos.getValueAt(i, 3).toString();
                Double monto = (Double) modeloIngresos.getValueAt(i, 4);
                String cajero = modeloIngresos.getValueAt(i, 5).toString();

                totalGeneral += monto;

                tablaIngresos.addCell(new Phrase(fecha, new Font(Font.FontFamily.HELVETICA, 9)));
                tablaIngresos.addCell(new Phrase(miembro, new Font(Font.FontFamily.HELVETICA, 9)));
                tablaIngresos.addCell(new Phrase(plan, new Font(Font.FontFamily.HELVETICA, 9)));
                tablaIngresos.addCell(new Phrase(cajero, new Font(Font.FontFamily.HELVETICA, 9)));
                tablaIngresos.addCell(new Phrase("$" + df.format(monto), new Font(Font.FontFamily.HELVETICA, 9)));
            }
            documento.add(tablaIngresos);

            Paragraph pTotal = new Paragraph("\nTOTAL INGRESOS HISTÓRICO: $" + df.format(totalGeneral), new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD));
            pTotal.setAlignment(Element.ALIGN_RIGHT);
            documento.add(pTotal);

        } else {
            documento.add(new Paragraph("No hay registros de ingresos.", new Font(Font.FontFamily.HELVETICA, 10, Font.ITALIC)));
        }

        documento.close();
        JOptionPane.showMessageDialog(this, "Reporte General creado en:\n" + file.getAbsolutePath());
        
        try {
            Desktop.getDesktop().open(file);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "No se pudo abrir el archivo automáticamente.");
        }

    } catch (DocumentException | IOException e) {
        System.err.println("Error PDF General: " + e);
        JOptionPane.showMessageDialog(this, "Error al generar PDF: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnPDFgeneralActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Admin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Admin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Admin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Admin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                // new Admin().setVisible(true); // No usar el constructor vacío
                
                // Para probar el diseño directamente (simulando un login)
                Usuario adminPrueba = new Usuario();
                adminPrueba.setNombre("Admin de Prueba");
                new Admin(adminPrueba).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnGenerarReporte;
    private javax.swing.JButton btnMiembroActualizar;
    private javax.swing.JButton btnMiembroAgregar;
    private javax.swing.JButton btnMiembroEliminar;
    private javax.swing.JButton btnMiembroLimpiar;
    private javax.swing.JButton btnPDF;
    private javax.swing.JButton btnPDFgeneral;
    private javax.swing.JButton btnPlanActualizar;
    private javax.swing.JButton btnPlanAgregar;
    private javax.swing.JButton btnPlanEliminar;
    private javax.swing.JButton btnPlanLimpiar;
    private javax.swing.JButton btnRefrescarActivos;
    private javax.swing.JButton btnRefrescarVencidos;
    private javax.swing.JButton btnUsuarioActualizar;
    private javax.swing.JButton btnUsuarioAgregar;
    private javax.swing.JButton btnUsuarioEliminar;
    private javax.swing.JButton btnUsuarioLimpiar;
    private javax.swing.JComboBox<String> cmbUsuarioRol;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTabbedPane jTabbedPane2;
    private javax.swing.JLabel lblTotalIngresos;
    private javax.swing.JPanel panelGestionMiembros;
    private javax.swing.JPanel panelGestionPlanes;
    private javax.swing.JPanel panelGestionUsuarios;
    private javax.swing.JPanel panelReporteActivos;
    private javax.swing.JPanel panelReporteIngresos;
    private javax.swing.JPanel panelReporteVencidos;
    private javax.swing.JPanel panelReportes;
    private javax.swing.JTable tblMiembros;
    private javax.swing.JTable tblMiembrosActivos;
    private javax.swing.JTable tblMiembrosVencidos;
    private javax.swing.JTable tblPlanes;
    private javax.swing.JTable tblReporteIngresos;
    private javax.swing.JTable tblUsuarios;
    private javax.swing.JTextField txtFechaFin;
    private javax.swing.JTextField txtFechaInicio;
    private javax.swing.JTextField txtMiembroApellido;
    private javax.swing.JTextField txtMiembroEmail;
    private javax.swing.JTextField txtMiembroFin;
    private javax.swing.JTextField txtMiembroId;
    private javax.swing.JTextField txtMiembroNombre;
    private javax.swing.JTextField txtMiembroTelefono;
    private javax.swing.JTextField txtPlanDuracion;
    private javax.swing.JTextField txtPlanId;
    private javax.swing.JTextField txtPlanNombre;
    private javax.swing.JTextField txtPlanPrecio;
    private javax.swing.JTextField txtUsuarioId;
    private javax.swing.JTextField txtUsuarioNombre;
    private javax.swing.JPasswordField txtUsuarioPassword;
    private javax.swing.JTextField txtUsuarioUsername;
    // End of variables declaration//GEN-END:variables
}