package Vista;

import Controlador.Controlador;
import modelo.Cita;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class DoctorF extends javax.swing.JFrame {
    
    private Controlador controlador;
    
    public DoctorF(Controlador controlador) {
        this.controlador = controlador;
        initComponents();
        cargarCitasDelDoctor();
        configurarBotones();
    }

    private void cargarCitasDelDoctor() { 
        String nombreDoctor = controlador.getNombreDoctorLogueado();
        if (nombreDoctor != null) {
            ArrayList<Cita> citas = controlador.getCitasPorDoctor(nombreDoctor);
            DefaultTableModel model = (DefaultTableModel) TablaLIstaPacientes.getModel();
            model.setRowCount(0); 
            model.setColumnIdentifiers(new String[]{"Nombre Paciente", "Fecha Cita", "Descripción"}); 
            for (Cita cita : citas) {
                model.addRow(new Object[]{
                    cita.getNombrePaciente(),
                    cita.getFecha(),
                    cita.getDescripcion()
                });
            }
        } else {
            JOptionPane.showMessageDialog(this, 
                "No se pudo identificar al doctor logueado", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void configurarBotones() { 
        BotonVolver.addActionListener(e -> volverAPaginaPrincipal()); 
        BotonConsultarPaciente.addActionListener(e -> consultarPaciente()); 
        BotonRecetar.addActionListener(e -> recetarMedicamento());
    }
    
    private void volverAPaginaPrincipal() {
        int respuesta = JOptionPane.showConfirmDialog(
            this,
            "¿Está seguro que desea volver a la página principal?",
            "Confirmar salida",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );
        
        if (respuesta == JOptionPane.YES_OPTION) {
            controlador.ocultarDoctorView();
            controlador.mostrarPaginaPrincipal();
        }
    }
    
    private void consultarPaciente() {
        int filaSeleccionada = TablaLIstaPacientes.getSelectedRow();
        
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(
                this,
                "Por favor, seleccione un paciente de la tabla para consultar.",
                "Paciente no seleccionado",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }
        
        // Obtener datos del paciente seleccionado
        String nombrePaciente = (String) TablaLIstaPacientes.getValueAt(filaSeleccionada, 0);
        String fechaCita = (String) TablaLIstaPacientes.getValueAt(filaSeleccionada, 1);
        String descripcion = (String) TablaLIstaPacientes.getValueAt(filaSeleccionada, 2);
        
        // Buscar información completa del paciente
        modelo.Paciente paciente = controlador.buscarPacientePorNombre(nombrePaciente);
        
        if (paciente != null) {
            // Mostrar información detallada del paciente
            String mensaje = String.format(
                "INFORMACIÓN DEL PACIENTE:\n\n" +
                "Nombre: %s\n" +
                "Cédula: %s\n" +
                "Género: %s\n" +
                "Teléfono: %s\n\n" +
                "INFORMACIÓN DE LA CITA:\n" +
                "Fecha: %s\n" +
                "Descripción: %s",
                paciente.getNombre(),
                paciente.getCedula(),
                paciente.getGenero(),
                paciente.getNumeroTelefono(),
                fechaCita,
                descripcion
            );
            
            JOptionPane.showMessageDialog(
                this,
                mensaje,
                "Consulta de Paciente - " + nombrePaciente,
                JOptionPane.INFORMATION_MESSAGE
            );
        } else {
            JOptionPane.showMessageDialog(
                this,
                "No se encontró información completa para el paciente: " + nombrePaciente,
                "Paciente no encontrado",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
    
    private void recetarMedicamento() {
        int filaSeleccionada = TablaLIstaPacientes.getSelectedRow();
        
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(
                this,
                "Por favor, seleccione un paciente de la tabla para recetar.",
                "Paciente no seleccionado",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }
        
        String nombrePaciente = (String) TablaLIstaPacientes.getValueAt(filaSeleccionada, 0);
        String fechaCita = (String) TablaLIstaPacientes.getValueAt(filaSeleccionada, 1);
        
        // Solicitar información de la receta
        String medicamento = JOptionPane.showInputDialog(
            this,
            "Ingrese el nombre del medicamento:",
            "Recetar Medicamento - " + nombrePaciente,
            JOptionPane.QUESTION_MESSAGE
        );
        
        if (medicamento == null || medicamento.trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Debe ingresar un nombre de medicamento válido.",
                "Medicamento requerido",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }
        
        String dosis = JOptionPane.showInputDialog(
            this,
            "Ingrese la dosis y frecuencia:",
            "Dosis del Medicamento",
            JOptionPane.QUESTION_MESSAGE
        );
        
        if (dosis == null || dosis.trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Debe ingresar la dosis y frecuencia del medicamento.",
                "Dosis requerida",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }
        
        String instrucciones = JOptionPane.showInputDialog(
            this,
            "Ingrese instrucciones adicionales:",
            "Instrucciones de Uso",
            JOptionPane.QUESTION_MESSAGE
        );
        
        // Crear el mensaje de confirmación
        String mensajeReceta = String.format(
            "RECETA MÉDICA\n\n" +
            "Paciente: %s\n" +
            "Fecha de cita: %s\n\n" +
            "MEDICAMENTO: %s\n" +
            "DOSIS: %s\n" +
            "INSTRUCCIONES: %s\n\n" +
            "¿Desea confirmar esta receta?",
            nombrePaciente,
            fechaCita,
            medicamento,
            dosis,
            instrucciones != null ? instrucciones : "Ninguna"
        );
        
        int confirmacion = JOptionPane.showConfirmDialog(
            this,
            mensajeReceta,
            "Confirmar Receta Médica",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );
        
        if (confirmacion == JOptionPane.YES_OPTION) {
            // Actualizar la descripción de la cita
            String nuevaDescripcion = "Receta: " + medicamento + " - Dosis: " + dosis;
            if (instrucciones != null && !instrucciones.trim().isEmpty()) {
                nuevaDescripcion += " - Instrucciones: " + instrucciones;
            }
            
            controlador.actualizarDescripcionCita(nombrePaciente, fechaCita, nuevaDescripcion);
            
            JOptionPane.showMessageDialog(
                this,
                "Receta médica registrada exitosamente para " + nombrePaciente,
                "Receta Confirmada",
                JOptionPane.INFORMATION_MESSAGE
            );
             
            cargarCitasDelDoctor();
        }
    }
     
    public void actualizarVista() {
        cargarCitasDelDoctor();
    }
    
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel4 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        PANELTABLA = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        TablaLIstaPacientes = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        BotonConsultarPaciente = new javax.swing.JButton();
        BotonRecetar = new javax.swing.JButton();
        BotonVolver = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));

        jPanel8.setBackground(new java.awt.Color(0, 0, 102));

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 297, Short.MAX_VALUE)
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 45, Short.MAX_VALUE)
        );

        jPanel6.setBackground(new java.awt.Color(0, 153, 153));

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 199, Short.MAX_VALUE)
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 103, Short.MAX_VALUE)
        );

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(0, 0, 102));
        jLabel9.setText("TRATAMIENTOS");

        PANELTABLA.setBackground(new java.awt.Color(255, 255, 255));

        TablaLIstaPacientes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3"
            }
        ));
        jScrollPane1.setViewportView(TablaLIstaPacientes);

        javax.swing.GroupLayout PANELTABLALayout = new javax.swing.GroupLayout(PANELTABLA);
        PANELTABLA.setLayout(PANELTABLALayout);
        PANELTABLALayout.setHorizontalGroup(
            PANELTABLALayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PANELTABLALayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 602, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        PANELTABLALayout.setVerticalGroup(
            PANELTABLALayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PANELTABLALayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 312, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel2.setText("PANTALLA DEL DOCTOR");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel3.setText("LISTA DE PACIENTES");

        BotonConsultarPaciente.setText("CONSULTAR PACIENTE");
        BotonConsultarPaciente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BotonConsultarPacienteActionPerformed(evt);
            }
        });

        BotonRecetar.setText("RECETAR");

        BotonVolver.setText("Volver");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(53, 53, 53)
                        .addComponent(jLabel9)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(71, 71, 71)
                .addComponent(BotonVolver, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(48, 48, 48)
                .addComponent(BotonConsultarPaciente)
                .addGap(52, 52, 52)
                .addComponent(BotonRecetar, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(PANELTABLA, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGap(15, 15, 15)
                                .addComponent(jLabel3))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGap(187, 187, 187)
                                .addComponent(jLabel2)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(PANELTABLA, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(BotonRecetar, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(BotonConsultarPaciente, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(BotonVolver, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(0, 24, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 12, Short.MAX_VALUE)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BotonConsultarPacienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonConsultarPacienteActionPerformed
        cargarCitasDelDoctor();
    }//GEN-LAST:event_BotonConsultarPacienteActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                //new Doctor().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BotonConsultarPaciente;
    private javax.swing.JButton BotonRecetar;
    private javax.swing.JButton BotonVolver;
    private javax.swing.JPanel PANELTABLA;
    private javax.swing.JTable TablaLIstaPacientes;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
