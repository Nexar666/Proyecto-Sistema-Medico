package Vista;

import Controlador.Controlador;
import javax.swing.JOptionPane;         

public class PacienteLogin extends javax.swing.JFrame {
    
    private Controlador controlador;
    
    public PacienteLogin(Controlador controlador) {
        this.controlador = controlador;
        initComponents();
        Validacoin.setVisible(false);
        ButonCrearCuenta.setVisible(false);
        NoCuenta.setVisible(false);
    }
 
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        TextFielUsuario = new javax.swing.JTextField();
        TextFieldContrasena = new javax.swing.JPasswordField();
        ButonIniciarSesion = new javax.swing.JButton();
        Validacoin = new javax.swing.JLabel();
        ButonVolver = new javax.swing.JButton();
        ButonCrearCuenta = new javax.swing.JButton();
        NoCuenta = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(204, 204, 255));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 24)); // NOI18N
        jLabel1.setText("ENTRA A TU CUENTA ");

        jLabel2.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 24)); // NOI18N
        jLabel2.setText("DE PACIENTE");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setText("USUARIO (CEDULA)");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel4.setText("CONTRASEÑA");

        TextFieldContrasena.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TextFieldContrasenaActionPerformed(evt);
            }
        });

        ButonIniciarSesion.setFont(new java.awt.Font("Microsoft YaHei", 1, 20)); // NOI18N
        ButonIniciarSesion.setText("INICIAR SESION");
        ButonIniciarSesion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ButonIniciarSesionActionPerformed(evt);
            }
        });

        Validacoin.setForeground(new java.awt.Color(255, 0, 0));
        Validacoin.setText("Los datos no son correctos !!");

        ButonVolver.setBackground(new java.awt.Color(204, 0, 0));
        ButonVolver.setFont(new java.awt.Font("Microsoft YaHei", 1, 16)); // NOI18N
        ButonVolver.setForeground(new java.awt.Color(255, 255, 255));
        ButonVolver.setText("< Volver");
        ButonVolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ButonVolverActionPerformed(evt);
            }
        });

        ButonCrearCuenta.setFont(new java.awt.Font("Microsoft YaHei", 1, 20)); // NOI18N
        ButonCrearCuenta.setText("CREAR CUENTA");
        ButonCrearCuenta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ButonCrearCuentaActionPerformed(evt);
            }
        });

        NoCuenta.setForeground(new java.awt.Color(51, 51, 51));
        NoCuenta.setText("No tienes una cuenta?");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(75, 75, 75)
                                .addComponent(jLabel2))
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(TextFieldContrasena, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 301, Short.MAX_VALUE)
                                .addComponent(TextFielUsuario, javax.swing.GroupLayout.Alignment.LEADING))))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(47, 47, 47)
                        .addComponent(jLabel1))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(84, 84, 84)
                        .addComponent(Validacoin))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(72, 72, 72)
                        .addComponent(ButonIniciarSesion))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(ButonVolver)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 48, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(ButonCrearCuenta, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(NoCuenta, javax.swing.GroupLayout.Alignment.TRAILING))))
                .addContainerGap(25, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addGap(35, 35, 35)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(TextFielUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(TextFieldContrasena, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(Validacoin)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(ButonIniciarSesion, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 33, Short.MAX_VALUE)
                .addComponent(NoCuenta)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ButonCrearCuenta, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ButonVolver, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(9, 9, 9))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(25, Short.MAX_VALUE)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(23, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void TextFieldContrasenaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TextFieldContrasenaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TextFieldContrasenaActionPerformed

    private void ButonIniciarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButonIniciarSesionActionPerformed
        String usuario = TextFielUsuario.getText();
        String contrasena = new String(TextFieldContrasena.getPassword());
        
        if (controlador.autenticarPaciente(usuario, contrasena)) {
            Validacoin.setVisible(false);
            controlador.ocultarPacienteLogin();
            controlador.mostrarPacienteView();
        } else {
            Validacoin.setVisible(true);
            NoCuenta.setVisible(true);
            ButonCrearCuenta.setVisible(true);
        }
    }//GEN-LAST:event_ButonIniciarSesionActionPerformed

    private void ButonVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButonVolverActionPerformed
        controlador.ocultarPacienteLogin();
        controlador.mostrarPaginaPrincipal();
    }//GEN-LAST:event_ButonVolverActionPerformed

    private void ButonCrearCuentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButonCrearCuentaActionPerformed
        String nombre = JOptionPane.showInputDialog(this, "Ingrese su nombre completo:", "Crear Cuenta", JOptionPane.QUESTION_MESSAGE);
    if (nombre == null || nombre.trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "El nombre es obligatorio.", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    
    String cedula = JOptionPane.showInputDialog(this, "Ingrese su cédula:", "Crear Cuenta", JOptionPane.QUESTION_MESSAGE);
    if (cedula == null || cedula.trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "La cédula es obligatoria.", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    
    // Verificar si ya existe un paciente con esa cédula
    if (controlador.pacienteExiste(cedula)) {
        JOptionPane.showMessageDialog(this, 
            "Ya existe un paciente registrado con la cédula: " + cedula + 
            "\nPor favor inicie sesión con sus credenciales.", 
            "Cuenta existente", 
            JOptionPane.WARNING_MESSAGE);
        return;
    }
    
    String genero = (String) JOptionPane.showInputDialog(this, 
        "Seleccione su género:", "Crear Cuenta", 
        JOptionPane.QUESTION_MESSAGE, null, 
        new String[]{"Masculino", "Femenino", "Otro"}, "Masculino");
    if (genero == null) return;
    
    String telefono = JOptionPane.showInputDialog(this, "Ingrese su número de teléfono:", "Crear Cuenta", JOptionPane.QUESTION_MESSAGE);
    if (telefono == null || telefono.trim().isEmpty()) {
        telefono = "No especificado";
    }
    
    String usuario = JOptionPane.showInputDialog(this, "Ingrese un nombre de usuario:", "Crear Cuenta", JOptionPane.QUESTION_MESSAGE);
    if (usuario == null || usuario.trim().isEmpty()) {
        usuario = cedula; // Usar cédula como usuario por defecto
    }
    
    String contrasena = JOptionPane.showInputDialog(this, "Ingrese una contraseña:", "Crear Cuenta", JOptionPane.QUESTION_MESSAGE);
    if (contrasena == null || contrasena.trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "La contraseña es obligatoria.", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    
    // Crear nuevo paciente
    modelo.Paciente nuevoPaciente = new modelo.Paciente(nombre, cedula, genero, telefono, usuario, contrasena);
    
    if (controlador.agregarPaciente(nuevoPaciente)) {
        JOptionPane.showMessageDialog(this, 
            "¡Cuenta creada exitosamente!\n\n" +
            "Nombre: " + nombre + "\n" +
            "Cédula: " + cedula + "\n" +
            "Usuario: " + usuario + "\n\n" +
            "Ahora puede iniciar sesión con su cédula y contraseña.", 
            "Cuenta Creada", 
            JOptionPane.INFORMATION_MESSAGE);
        
        // Limpiar campos
        TextFielUsuario.setText("");
        TextFieldContrasena.setText("");
    } else {
        JOptionPane.showMessageDialog(this, 
            "Error: Ya existe un paciente con esa cédula.", 
            "Error", 
            JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_ButonCrearCuentaActionPerformed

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
            java.util.logging.Logger.getLogger(PacienteLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(PacienteLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(PacienteLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(PacienteLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                //new PacienteLogin().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ButonCrearCuenta;
    private javax.swing.JButton ButonIniciarSesion;
    private javax.swing.JButton ButonVolver;
    private javax.swing.JLabel NoCuenta;
    private javax.swing.JTextField TextFielUsuario;
    private javax.swing.JPasswordField TextFieldContrasena;
    private javax.swing.JLabel Validacoin;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    // End of variables declaration//GEN-END:variables
}
