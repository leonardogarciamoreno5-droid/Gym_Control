package Gym;
import Gym.MiembroDAO;
import Gym.PlanDAO;
import Gym.PagoDAO;
import Gym.AsistenciaDAO;
import Gym.Usuario;
import Gym.Plan;
import Gym.Miembro;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;
import java.util.List;
import java.sql.Date;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.Color; 
import java.time.LocalDate;

public class Cajero extends javax.swing.JFrame {

    private Usuario cajero; 
    private Miembro miembroEncontrado;   
    private MiembroDAO miembroDAO;
    private PlanDAO planDAO;
    private PagoDAO pagoDAO;
    private AsistenciaDAO asistenciaDAO;

    public Cajero(Usuario user) {
        initComponents();
        this.setLocationRelativeTo(null);

        this.cajero = user;
        this.setTitle("Panel de Cajero - " + this.cajero.getNombre());
        
        this.miembroDAO = new MiembroDAO();
        this.planDAO = new PlanDAO();
        this.pagoDAO = new PagoDAO();
        this.asistenciaDAO = new AsistenciaDAO();
        
        cargarPlanesComboBox();
        cargarTablaVencidos();
        resetPanelAcceso();       
        
        tblMiembros.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                tblMiembrosMouseClicked(e);
            }
        });
    }

    private void cargarPlanesComboBox() {
        cmbPlanes.removeAllItems(); 
        List<Plan> planes = planDAO.listarPlanes();
        for (Plan plan : planes) {
            cmbPlanes.addItem(plan); 
        }
    }
    

    private void resetPanelAcceso() {
        this.miembroEncontrado = null;
        txtBuscarMiembro.setText("");
        txtIdMiembroOculto.setText("");
        txtNombreMiembro.setText("");
        txtVencimiento.setText("");
        
        lblEstatusAcceso.setText("Ingrese ID o Teléfono para buscar");
        lblEstatusAcceso.setForeground(Color.BLACK);
        
        btnRegistrarAsistencia.setEnabled(false);
        btnProcesarPago.setEnabled(false);
    }           

    
    private void cargarTablaActivos() {
        DefaultTableModel modelo = miembroDAO.listarMiembrosActivos();
        tblMiembros.setModel(modelo);
    }
    
    private void cargarTablaVencidos() {
        DefaultTableModel modelo = miembroDAO.listarMiembrosVencidos();
        tblMiembros.setModel(modelo);
    }
    
    private void tblMiembrosMouseClicked(MouseEvent e) {
        int fila = tblMiembros.getSelectedRow();
        if (fila >= 0) {
            txtId.setText(tblMiembros.getValueAt(fila, 0).toString());
            txtNombre.setText(tblMiembros.getValueAt(fila, 1).toString());
            txtApellido.setText(tblMiembros.getValueAt(fila, 2).toString());
            txtTelefono.setText(tblMiembros.getValueAt(fila, 3).toString());
            
            Object email = tblMiembros.getValueAt(fila, 4);
            txtEmail.setText(email != null ? email.toString() : "");
        }
    }
    


    

    public Cajero() {
        initComponents();
        this.setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        panelAccesoPagos = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtBuscarMiembro = new javax.swing.JTextField();
        btnBuscar = new javax.swing.JButton();
        lblEstatusAcceso = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        txtNombreMiembro = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtVencimiento = new javax.swing.JTextField();
        txtIdMiembroOculto = new javax.swing.JTextField();
        btnRegistrarAsistencia = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        cmbPlanes = new javax.swing.JComboBox<>();
        btnProcesarPago = new javax.swing.JButton();
        panelGestionMiembros = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        txtApellido = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        txtTelefono = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        btnAgregarMiembro = new javax.swing.JButton();
        btnActualizarMiembro = new javax.swing.JButton();
        btnLimpiarCampos = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblMiembros = new javax.swing.JTable();
        btnListarActivos = new javax.swing.JButton();
        btnListarVencidos = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jTabbedPane1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("1. Control de Acceso (Check-In)"));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel1.setText("Buscar Miembro (ID, Teléfono o Nombre):");

        txtBuscarMiembro.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        btnBuscar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });

        lblEstatusAcceso.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblEstatusAcceso.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblEstatusAcceso.setText("ESTATUS");
        lblEstatusAcceso.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblEstatusAcceso, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(txtBuscarMiembro)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtBuscarMiembro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBuscar))
                .addGap(18, 18, 18)
                .addComponent(lblEstatusAcceso, javax.swing.GroupLayout.DEFAULT_SIZE, 62, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder("2. Acciones del Miembro"));

        jLabel3.setText("Nombre:");

        txtNombreMiembro.setEditable(false);

        jLabel4.setText("Vencimiento:");

        txtVencimiento.setEditable(false);

        txtIdMiembroOculto.setEditable(false);
        txtIdMiembroOculto.setEnabled(false);

        btnRegistrarAsistencia.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnRegistrarAsistencia.setText("Registrar Asistencia (Check-In)");
        btnRegistrarAsistencia.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarAsistenciaActionPerformed(evt);
            }
        });

        jLabel5.setText("Renovar / Comprar Plan:");

        btnProcesarPago.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnProcesarPago.setText("Procesar Pago");
        btnProcesarPago.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProcesarPagoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnProcesarPago, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnRegistrarAsistencia, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtNombreMiembro, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtVencimiento, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 284, Short.MAX_VALUE)
                        .addComponent(txtIdMiembroOculto, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(cmbPlanes, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtNombreMiembro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4)
                    .addComponent(txtVencimiento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtIdMiembroOculto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(btnRegistrarAsistencia, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmbPlanes, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnProcesarPago, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(53, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout panelAccesoPagosLayout = new javax.swing.GroupLayout(panelAccesoPagos);
        panelAccesoPagos.setLayout(panelAccesoPagosLayout);
        panelAccesoPagosLayout.setHorizontalGroup(
            panelAccesoPagosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelAccesoPagosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelAccesoPagosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        panelAccesoPagosLayout.setVerticalGroup(
            panelAccesoPagosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelAccesoPagosLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Acceso y Pagos", panelAccesoPagos);

        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder("Datos del Miembro"));

        jLabel7.setText("ID:");

        txtId.setEditable(false);

        jLabel8.setText("Nombre:");

        jLabel9.setText("Apellido:");

        jLabel10.setText("Teléfono:");

        jLabel11.setText("Email:");

        btnAgregarMiembro.setText("Agregar Nuevo");
        btnAgregarMiembro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarMiembroActionPerformed(evt);
            }
        });

        btnActualizarMiembro.setText("Actualizar");
        btnActualizarMiembro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarMiembroActionPerformed(evt);
            }
        });

        btnLimpiarCampos.setText("Limpiar");
        btnLimpiarCampos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarCamposActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtId)
                    .addComponent(txtNombre)
                    .addComponent(txtApellido)
                    .addComponent(txtTelefono)
                    .addComponent(txtEmail)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel7)
                            .addComponent(jLabel8)
                            .addComponent(jLabel9)
                            .addComponent(jLabel10)
                            .addComponent(jLabel11))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(btnAgregarMiembro, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(btnActualizarMiembro, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 15, Short.MAX_VALUE)
                        .addComponent(btnLimpiarCampos, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtApellido, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel11)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnAgregarMiembro)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnActualizarMiembro)
                    .addComponent(btnLimpiarCampos))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        tblMiembros.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nombre", "Apellido", "Teléfono", "Email", "Registro", "Fin Membresía"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblMiembros);

        btnListarActivos.setText("Ver Miembros Activos");
        btnListarActivos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnListarActivosActionPerformed(evt);
            }
        });

        btnListarVencidos.setText("Ver Miembros Vencidos / Nuevos");
        btnListarVencidos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnListarVencidosActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelGestionMiembrosLayout = new javax.swing.GroupLayout(panelGestionMiembros);
        panelGestionMiembros.setLayout(panelGestionMiembrosLayout);
        panelGestionMiembrosLayout.setHorizontalGroup(
            panelGestionMiembrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelGestionMiembrosLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelGestionMiembrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelGestionMiembrosLayout.createSequentialGroup()
                        .addComponent(btnListarActivos)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnListarVencidos))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 633, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelGestionMiembrosLayout.setVerticalGroup(
            panelGestionMiembrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelGestionMiembrosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelGestionMiembrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(panelGestionMiembrosLayout.createSequentialGroup()
                        .addGroup(panelGestionMiembrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnListarActivos)
                            .addComponent(btnListarVencidos))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 393, Short.MAX_VALUE)))
                .addContainerGap())
        );

        jTabbedPane1.addTab("Gestión de Miembros", panelGestionMiembros);

        jButton1.setBackground(new java.awt.Color(204, 0, 0));
        jButton1.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jButton1.setText("Salir");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jButton1))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jButton1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 469, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(39, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnRegistrarAsistenciaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarAsistenciaActionPerformed
        // TODO add your handling code here:
         if (this.miembroEncontrado == null) return;
        
        int idMiembro = miembroEncontrado.getId_miembro();
        asistenciaDAO.registrarAsistencia(idMiembro);
        
        JOptionPane.showMessageDialog(this, "Asistencia registrada para " + miembroEncontrado.getNombre());
        
        btnRegistrarAsistencia.setEnabled(false);
    }//GEN-LAST:event_btnRegistrarAsistenciaActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        // TODO add your handling code here:
        String criterio = txtBuscarMiembro.getText().trim();
        if (criterio.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El campo de búsqueda está vacío", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        this.miembroEncontrado = miembroDAO.buscarMiembro(criterio);
        
        if (this.miembroEncontrado == null) {
            JOptionPane.showMessageDialog(this, "Miembro no encontrado", "Búsqueda Fallida", JOptionPane.ERROR_MESSAGE);
            resetPanelAcceso();
            return;
        }
        
        txtIdMiembroOculto.setText(String.valueOf(miembroEncontrado.getId_miembro()));
        txtNombreMiembro.setText(miembroEncontrado.getNombre() + " " + miembroEncontrado.getApellido());
        
        Date fechaFin = miembroEncontrado.getFecha_fin_membresia();
        LocalDate hoy = LocalDate.now();
        
        if (fechaFin == null) {
            txtVencimiento.setText("N/A");
            lblEstatusAcceso.setText("SIN MEMBRESÍA ACTIVA");
            lblEstatusAcceso.setForeground(new Color(204, 102, 0)); 
            
            btnRegistrarAsistencia.setEnabled(false);
            btnProcesarPago.setEnabled(true);
            
        } else if (fechaFin.toLocalDate().isBefore(hoy)) {
            txtVencimiento.setText(fechaFin.toString());
            lblEstatusAcceso.setText("MEMBRESÍA VENCIDA - RENOVAR");
            lblEstatusAcceso.setForeground(Color.RED);
            
            btnRegistrarAsistencia.setEnabled(false);
            btnProcesarPago.setEnabled(true);
            
        } else {
            txtVencimiento.setText(fechaFin.toString());
            lblEstatusAcceso.setText("ACCESO PERMITIDO");
            lblEstatusAcceso.setForeground(new Color(0, 153, 51)); 
            
            btnRegistrarAsistencia.setEnabled(true);
            btnProcesarPago.setEnabled(true); 
        }
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        LoginPrincipal menu = new LoginPrincipal();
        menu.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void btnProcesarPagoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProcesarPagoActionPerformed
        // TODO add your handling code here:
                if (this.miembroEncontrado == null || cmbPlanes.getSelectedItem() == null) {
             JOptionPane.showMessageDialog(this, "Debe seleccionar un miembro y un plan", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int idMiembro = this.miembroEncontrado.getId_miembro();
        int idCajero = this.cajero.getId_usuario();
        Plan planSeleccionado = (Plan) cmbPlanes.getSelectedItem();
        int idPlan = planSeleccionado.getId_plan();
        
        int confirm = JOptionPane.showConfirmDialog(this, 
                "Procesar pago de " + planSeleccionado.getPrecio() + " por el " + planSeleccionado.getNombre_plan() + "?", 
                "Confirmar Pago", 
                JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            boolean exito = pagoDAO.procesarPago(idMiembro, idPlan, idCajero);
            
            if (exito) {
                JOptionPane.showMessageDialog(this, "Pago procesado correctamente.");
            } else {
                 JOptionPane.showMessageDialog(this, "Falló el procesamiento del pago.", "Error de Transacción", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnProcesarPagoActionPerformed

    private void btnActualizarMiembroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarMiembroActionPerformed
        // TODO add your handling code here:
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un miembro de la tabla", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        } 
         if (txtNombre.getText().trim().isEmpty() || 
            txtApellido.getText().trim().isEmpty() || 
            txtTelefono.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nombre, Apellido y Teléfono son obligatorios.", "Campos Vacíos", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (txtNombre.getText().matches(".*\\d.*")) {
            JOptionPane.showMessageDialog(this, "El Nombre no puede contener números.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
            txtNombre.requestFocus();
            return;
        }

        if (txtApellido.getText().matches(".*\\d.*")) {
            JOptionPane.showMessageDialog(this, "El Apellido no puede contener números.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
            txtApellido.requestFocus();
            return;
        }

        if (!txtTelefono.getText().trim().matches("\\d+")) {
             JOptionPane.showMessageDialog(this, "El Teléfono debe contener solo números.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
             txtTelefono.requestFocus();
             return;
        }
        
        Miembro miembroOriginal = miembroDAO.buscarMiembro(txtId.getText());
        
        Miembro miembroActualizado = new Miembro();
        miembroActualizado.setId_miembro(Integer.parseInt(txtId.getText()));
        miembroActualizado.setNombre(txtNombre.getText());
        miembroActualizado.setApellido(txtApellido.getText());
        miembroActualizado.setTelefono(txtTelefono.getText());
        miembroActualizado.setEmail(txtEmail.getText());
        
        miembroActualizado.setFecha_fin_membresia(miembroOriginal.getFecha_fin_membresia()); 
        
        if (miembroDAO.actualizarMiembro(miembroActualizado)) {
            JOptionPane.showMessageDialog(this, "Miembro actualizado correctamente");
            cargarTablaVencidos();

        }
    }//GEN-LAST:event_btnActualizarMiembroActionPerformed

    private void btnAgregarMiembroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarMiembroActionPerformed
        // TODO add your handling code here:                                                
        
        if (txtNombre.getText().trim().isEmpty() || 
            txtApellido.getText().trim().isEmpty() || 
            txtTelefono.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nombre, Apellido y Teléfono son obligatorios.", "Campos Vacíos", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (txtNombre.getText().matches(".*\\d.*")) {
            JOptionPane.showMessageDialog(this, "El Nombre no puede contener números.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
            txtNombre.requestFocus();
            return;
        }

        if (txtApellido.getText().matches(".*\\d.*")) {
            JOptionPane.showMessageDialog(this, "El Apellido no puede contener números.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
            txtApellido.requestFocus();
            return;
        }

        if (!txtTelefono.getText().trim().matches("\\d+")) {
             JOptionPane.showMessageDialog(this, "El Teléfono debe contener solo números.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
             txtTelefono.requestFocus();
             return;
        }

        Miembro miembro = new Miembro();
        miembro.setNombre(txtNombre.getText().trim());
        miembro.setApellido(txtApellido.getText().trim());
        miembro.setTelefono(txtTelefono.getText().trim());
        miembro.setEmail(txtEmail.getText().trim()); 
        
        if (miembroDAO.agregarMiembro(miembro)) {
            JOptionPane.showMessageDialog(this, "Miembro agregado correctamente.\nAhora puede asignarle una membresía en la pestaña 'Acceso y Pagos'.");
            cargarTablaVencidos(); 
        }
    }//GEN-LAST:event_btnAgregarMiembroActionPerformed

    private void btnLimpiarCamposActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarCamposActionPerformed
        // TODO add your handling code here:
        txtId.setText("");
        txtNombre.setText("");
        txtApellido.setText("");
        txtTelefono.setText("");
        txtEmail.setText("");
    }//GEN-LAST:event_btnLimpiarCamposActionPerformed

    private void btnListarActivosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnListarActivosActionPerformed
        // TODO add your handling code here:
        cargarTablaActivos();
    }//GEN-LAST:event_btnListarActivosActionPerformed

    private void btnListarVencidosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnListarVencidosActionPerformed
        // TODO add your handling code here:
        cargarTablaVencidos();
    }//GEN-LAST:event_btnListarVencidosActionPerformed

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
            java.util.logging.Logger.getLogger(Cajero.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Cajero.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Cajero.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Cajero.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                // new Cajero().setVisible(true); // No usar
                
                // Para pruebas de diseño (simulando un login)
                Usuario cajeroPrueba = new Usuario();
                cajeroPrueba.setId_usuario(2); // ID de prueba
                cajeroPrueba.setNombre("Cajero de Prueba");
                new Cajero(cajeroPrueba).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizarMiembro;
    private javax.swing.JButton btnAgregarMiembro;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnLimpiarCampos;
    private javax.swing.JButton btnListarActivos;
    private javax.swing.JButton btnListarVencidos;
    private javax.swing.JButton btnProcesarPago;
    private javax.swing.JButton btnRegistrarAsistencia;
    private javax.swing.JComboBox<Plan> cmbPlanes;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JLabel lblEstatusAcceso;
    private javax.swing.JPanel panelAccesoPagos;
    private javax.swing.JPanel panelGestionMiembros;
    private javax.swing.JTable tblMiembros;
    private javax.swing.JTextField txtApellido;
    private javax.swing.JTextField txtBuscarMiembro;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtIdMiembroOculto;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtNombreMiembro;
    private javax.swing.JTextField txtTelefono;
    private javax.swing.JTextField txtVencimiento;
    // End of variables declaration//GEN-END:variables
}