package Vista;

import Controlador.Controlador;
import Controlador.ControladorPaciente;
import javax.swing.table.DefaultTableModel;

public class PacienteF extends javax.swing.JFrame {

    private Controlador controlador;
    private ControladorPaciente controladorPaciente;
    
    public PacienteF(Controlador controlador) {
        this.controlador = controlador;
        this.controladorPaciente = new ControladorPaciente(controlador);
        initComponents();
        configurarComponentes();
        cargarDatos();
    }
    
    // Agregar este método en la clase PacienteF
    private void cargarHistorialCitas() {
        java.util.ArrayList<Object[]> citasData = controladorPaciente.obtenerCitasPaciente();
        DefaultTableModel model = (DefaultTableModel) tablaHistorialCitas.getModel();
        model.setRowCount(0);
        
        if (citasData != null && !citasData.isEmpty()) {
            for (Object[] cita : citasData) {
                model.addRow(new Object[]{
                    cita[0], // Fecha
                    cita[1], // Doctor
                    cita[2]  // Descripción
                });
            }
        } else {
            // Mostrar mensaje si no hay citas
            model.addRow(new Object[]{"No hay citas registradas", "", ""});
        }
    }

// Y agregar esta configuración en el método configurarComponentes()
    private void configurarComponentes() { 
        setLocationRelativeTo(null);
        configurarTablaHistorial();
        cargarHistorialCitas(); // Llamar aquí para cargar las citas al iniciar
    }


private void configurarTablaHistorial() {
    DefaultTableModel model = new DefaultTableModel();
    model.addColumn("Fecha");
    model.addColumn("Doctor");
    model.addColumn("Descripción");
    tablaHistorialCitas.setModel(model);
}
    
    
 
    private void cargarDatos() {
        cargarInformacionPersonal();
    }

    private void cargarInformacionPersonal() { 
        String[] datos = controladorPaciente.obtenerDatosPaciente();
    
        if (datos != null) {
            LabelNombre.setText(datos[0] != null ? datos[0] : "---");
            LabelCedula.setText(datos[1] != null ? datos[1] : "---");
            LabelGenero.setText(datos[2] != null ? datos[2] : "---");
            LaberTelefono.setText(datos[3] != null ? datos[3] : "---");
        } else { 
            LabelNombre.setText("---");
            LabelCedula.setText("---");
            LabelGenero.setText("---");
            LaberTelefono.setText("---");
        }
    }

   

    private void volverAPaginaPrincipal() {
        controlador.ocultarPacienteView();
        controlador.mostrarPaginaPrincipal();
    }

    private void editarDatosPaciente() {
        // Obtener datos actuales del paciente logueado
        String[] datosActuales = controladorPaciente.obtenerDatosPaciente();
        
        if (datosActuales == null) {
            javax.swing.JOptionPane.showMessageDialog(this, 
                "No se pudo cargar la información del paciente.", 
                "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Diálogo para editar nombre
        String nuevoNombre = (String) javax.swing.JOptionPane.showInputDialog(
            this, "Nombre:", "Editar Nombre", 
            javax.swing.JOptionPane.QUESTION_MESSAGE, null, null, datosActuales[0]
        );
        if (nuevoNombre == null) return;

        // Diálogo para editar teléfono
        String nuevoTelefono = (String) javax.swing.JOptionPane.showInputDialog(
            this, "Teléfono:", "Editar Teléfono", 
            javax.swing.JOptionPane.QUESTION_MESSAGE, null, null, datosActuales[3]
        );
        if (nuevoTelefono == null) return;

        // Diálogo para editar género
        String nuevoGenero = (String) javax.swing.JOptionPane.showInputDialog(
            this, "Género:", "Editar Género", 
            javax.swing.JOptionPane.QUESTION_MESSAGE, null, 
            controladorPaciente.obtenerOpcionesGenero(), 
            controladorPaciente.obtenerGeneroActual()
        );
        if (nuevoGenero == null) return;

        // Intentar actualizar datos
        if (controladorPaciente.editarDatosPaciente(nuevoNombre, nuevoTelefono, nuevoGenero)) {
            javax.swing.JOptionPane.showMessageDialog(this, 
                "Datos actualizados exitosamente!", "Éxito", 
                javax.swing.JOptionPane.INFORMATION_MESSAGE);
            cargarInformacionPersonal(); // Recargar datos actualizados
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, 
                "Error al actualizar los datos. Verifique que los campos no estén vacíos.", 
                "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void actualizarVista() {
        cargarInformacionPersonal();
        cargarHistorialCitas();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        LaberTelefono = new javax.swing.JLabel();
        LabelGenero = new javax.swing.JLabel();
        LabelCedula = new javax.swing.JLabel();
        LabelNombre = new javax.swing.JLabel();
        BotonVolver = new javax.swing.JButton();
        BotonEditar = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaHistorialCitas = new javax.swing.JTable();
        jLabel5 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jTabbedPane1.setBackground(new java.awt.Color(255, 255, 255));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel1.setText("Nombre:");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel2.setText("Cedula");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setText("Genero");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setText("Numero de telefono");

        LaberTelefono.setText("jLabel5");

        LabelGenero.setText("jLabel5");

        LabelCedula.setText("jLabel5");

        LabelNombre.setText("jLabel5");

        BotonVolver.setText("Boton Volver");
        BotonVolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BotonVolverActionPerformed(evt);
            }
        });

        BotonEditar.setText("EditarDatos");
        BotonEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BotonEditarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(86, 86, 86)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addComponent(jLabel3)
                    .addComponent(jLabel2)
                    .addComponent(jLabel1))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(LabelNombre)
                    .addComponent(LabelCedula)
                    .addComponent(LabelGenero)
                    .addComponent(LaberTelefono))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(BotonVolver, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 144, Short.MAX_VALUE)
                .addComponent(BotonEditar, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(72, 72, 72))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(63, 63, 63)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(LabelNombre))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(LabelCedula))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(LabelGenero))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(LaberTelefono))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 49, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BotonVolver, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BotonEditar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(34, 34, 34))
        );

        jTabbedPane1.addTab("Informacion paciente", jPanel1);

        tablaHistorialCitas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tablaHistorialCitas);

        jLabel5.setText("jLabel5");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 463, Short.MAX_VALUE)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(185, 185, 185)
                .addComponent(jLabel5)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 204, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35)
                .addComponent(jLabel5)
                .addGap(0, 53, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Informacion de citas", jPanel3);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BotonVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonVolverActionPerformed
        volverAPaginaPrincipal();
    }//GEN-LAST:event_BotonVolverActionPerformed

    private void BotonEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonEditarActionPerformed
        editarDatosPaciente();
    }//GEN-LAST:event_BotonEditarActionPerformed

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
            java.util.logging.Logger.getLogger(PacienteF.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(PacienteF.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(PacienteF.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(PacienteF.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BotonEditar;
    private javax.swing.JButton BotonVolver;
    private javax.swing.JLabel LabelCedula;
    private javax.swing.JLabel LabelGenero;
    private javax.swing.JLabel LabelNombre;
    private javax.swing.JLabel LaberTelefono;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTable tablaHistorialCitas;
    // End of variables declaration//GEN-END:variables
}
