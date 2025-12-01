package Vista;

import Controlador.Controlador;
import modelo.Cita;
import javax.swing.table.DefaultTableModel;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JOptionPane;

public class Recepcionista extends javax.swing.JFrame {

    private Controlador controlador;
    private DefaultTableModel modeloTabla;
    
    public Recepcionista(Controlador controlador) { 
        this.controlador = controlador;
        initComponents();
        cargarDoctoresEnCombo();
        configurarTabla();
        configurarSpinners();
        configurarBotones();
    } 
    
    private boolean validarDisponibilidadDoctor(String doctor, String fechaCompleta) {
    try {
        SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        Date nuevaFecha = format.parse(fechaCompleta);
        
        for (Cita citaExistente : controlador.getCitas()) {
            if (citaExistente.getDoctorAsignado().equals(doctor)) {
                try {
                    Date fechaExistente = format.parse(citaExistente.getFecha());
                    
                    // Calcular diferencia en minutos
                    long diferencia = Math.abs(nuevaFecha.getTime() - fechaExistente.getTime());
                    long minutosDiferencia = diferencia / (60 * 1000);
                    
                    // Si hay menos de 60 minutos de diferencia, no está disponible
                    if (minutosDiferencia < 60) {
                        return false;
                    }
                } catch (Exception e) {
                    // Si hay error al parsear una fecha, continuar con la siguiente cita
                    continue;
                }
            }
        }
        return true;
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this,
            "Error al validar disponibilidad: " + e.getMessage(),
            "Error",
            JOptionPane.ERROR_MESSAGE);
        return false;
    }
}

    
    public void actualizarDoctoresYEspecialidades() {
        cargarDoctoresEnCombo();
    }
    
    private void cargarDoctoresEnCombo() { 
        // Guardar selección actual
        String especialidadSeleccionada = (String) ComboEspecialidad.getSelectedItem();
        String doctorSeleccionado = (String) ComboMedico.getSelectedItem();
        
        ComboMedico.removeAllItems();
        ComboEspecialidad.removeAllItems(); 
        
        // Cargar especialidades desde MongoDB
        for (String especialidad : controlador.getEspecialidades()) {
            ComboEspecialidad.addItem(especialidad);
        }
     
        if (ComboEspecialidad.getItemCount() > 0) {
            // Restaurar selección anterior o usar la primera
            if (especialidadSeleccionada != null && controlador.getEspecialidades().contains(especialidadSeleccionada)) {
                ComboEspecialidad.setSelectedItem(especialidadSeleccionada);
                cargarDoctoresPorEspecialidad(especialidadSeleccionada);
                
                // Restaurar doctor seleccionado si existe
                if (doctorSeleccionado != null) {
                    for (int i = 0; i < ComboMedico.getItemCount(); i++) {
                        if (ComboMedico.getItemAt(i).equals(doctorSeleccionado)) {
                            ComboMedico.setSelectedIndex(i);
                            break;
                        }
                    }
                }
            } else {
                String primeraEspecialidad = (String) ComboEspecialidad.getItemAt(0);
                ComboEspecialidad.setSelectedItem(primeraEspecialidad);
                cargarDoctoresPorEspecialidad(primeraEspecialidad);
            }
        }
    }
    
    private void cargarDoctoresPorEspecialidad(String especialidad) {
        // Guardar selección actual
        String doctorSeleccionado = (String) ComboMedico.getSelectedItem();
        
        ComboMedico.removeAllItems();
        
        // Cargar doctores desde MongoDB para la especialidad seleccionada
        for (String doctor : controlador.getDoctoresPorEspecialidad(especialidad)) {
            ComboMedico.addItem(doctor);
        }
        
        // Restaurar selección anterior si existe
        if (doctorSeleccionado != null && ComboMedico.getItemCount() > 0) {
            for (int i = 0; i < ComboMedico.getItemCount(); i++) {
                if (ComboMedico.getItemAt(i).equals(doctorSeleccionado)) {
                    ComboMedico.setSelectedIndex(i);
                    return;
                }
            }
        }
        
        // Si no se pudo restaurar, seleccionar el primero
        if (ComboMedico.getItemCount() > 0) {
            ComboMedico.setSelectedIndex(0);
        }
    }
    
    private void configurarTabla() {
        modeloTabla = new DefaultTableModel();
        modeloTabla.addColumn("Paciente");
        modeloTabla.addColumn("Cédula");
        modeloTabla.addColumn("Doctor");
        modeloTabla.addColumn("Fecha");
        modeloTabla.addColumn("Descripción"); 
        tablaUsuarios.setModel(modeloTabla);
        actualizarTabla();
    }
    
    private void configurarSpinners() { 
        SpinnerFecha.setModel(new javax.swing.SpinnerDateModel(new Date(), null, null, java.util.Calendar.DAY_OF_MONTH));
        SpinnerFecha.setEditor(new javax.swing.JSpinner.DateEditor(SpinnerFecha, "dd/MM/yyyy"));
         
        SpinnerHora.setModel(new javax.swing.SpinnerDateModel(new Date(), null, null, java.util.Calendar.HOUR_OF_DAY));
        SpinnerHora.setEditor(new javax.swing.JSpinner.DateEditor(SpinnerHora, "HH:mm"));
    }
    
    private void configurarBotones() {
        BotonVolver.addActionListener(e -> volverAPaginaPrincipal());
        BotonActualizar.addActionListener(e -> actualizarTabla());
        BotonEliminarReguistros.addActionListener(e -> eliminarRegistros());
        BotonCancelarCita.addActionListener(e -> cancelarCita());
        BotonReprogramar.addActionListener(e -> reprogramarCita());
    }
    
    private void actualizarTabla() {
        modeloTabla.setRowCount(0);
        for (Cita cita : controlador.getCitas()) {
            // Buscar la cédula del paciente
            String cedula = "";
            modelo.Paciente paciente = controlador.buscarPacientePorNombre(cita.getNombrePaciente());
            if (paciente != null) {
                cedula = paciente.getCedula();
            }
            
            modeloTabla.addRow(new Object[]{
                cita.getNombrePaciente(),
                cedula,
                cita.getDoctorAsignado(),
                cita.getFecha(),
                cita.getDescripcion()
            });
        }
    }
    
    private void limpiarFormulario() {
        textFieldNombre.setText("");
        textFieldCedula.setText("");
        ComboMedico.setSelectedIndex(0);
        ComboEspecialidad.setSelectedIndex(0);
        SpinnerFecha.setValue(new Date());
        SpinnerHora.setValue(new Date());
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
            controlador.ocultarRecepcionista();
            controlador.mostrarPaginaPrincipal();
        }
    }
    
    private void eliminarRegistros() {
        int filaSeleccionada = tablaUsuarios.getSelectedRow();
        
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(
                this,
                "Por favor, seleccione una cita de la tabla para eliminar.",
                "Cita no seleccionada",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }
        
        String nombrePaciente = (String) tablaUsuarios.getValueAt(filaSeleccionada, 0);
        String fecha = (String) tablaUsuarios.getValueAt(filaSeleccionada, 3);
        
        int confirmacion = JOptionPane.showConfirmDialog(
            this,
            "¿Está seguro que desea eliminar la cita de " + nombrePaciente + " programada para " + fecha + "?",
            "Confirmar eliminación",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );
        
        if (confirmacion == JOptionPane.YES_OPTION) {
            if (controlador.eliminarCita(nombrePaciente, fecha)) {
                JOptionPane.showMessageDialog(
                    this,
                    "Cita eliminada exitosamente.",
                    "Eliminación exitosa",
                    JOptionPane.INFORMATION_MESSAGE
                );
                actualizarTabla();
            } else {
                JOptionPane.showMessageDialog(
                    this,
                    "Error al eliminar la cita.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }
    
    private void cancelarCita() {
        int filaSeleccionada = tablaUsuarios.getSelectedRow();
        
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(
                this,
                "Por favor, seleccione una cita de la tabla para cancelar.",
                "Cita no seleccionada",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }
        
        String nombrePaciente = (String) tablaUsuarios.getValueAt(filaSeleccionada, 0);
        String fecha = (String) tablaUsuarios.getValueAt(filaSeleccionada, 3);
        
        int confirmacion = JOptionPane.showConfirmDialog(
            this,
            "¿Está seguro que desea cancelar la cita de " + nombrePaciente + " programada para " + fecha + "?",
            "Confirmar cancelación",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );
        
        if (confirmacion == JOptionPane.YES_OPTION) {
            if (controlador.eliminarCita(nombrePaciente, fecha)) {
                JOptionPane.showMessageDialog(
                    this,
                    "Cita cancelada exitosamente.",
                    "Cancelación exitosa",
                    JOptionPane.INFORMATION_MESSAGE
                );
                actualizarTabla();
            } else {
                JOptionPane.showMessageDialog(
                    this,
                    "Error al cancelar la cita.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }
    
    private void reprogramarCita() {
        int filaSeleccionada = tablaUsuarios.getSelectedRow();
        
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(
                this,
                "Por favor, seleccione una cita de la tabla para reprogramar.",
                "Cita no seleccionada",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }
        
        String nombrePaciente = (String) tablaUsuarios.getValueAt(filaSeleccionada, 0);
        String fechaActual = (String) tablaUsuarios.getValueAt(filaSeleccionada, 3);
        
        // Crear diálogo para nueva fecha
        try {
            Date fechaHora = (Date) SpinnerFecha.getValue();
            Date hora = (Date) SpinnerHora.getValue();
            
            SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
            SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm");
            
            String nuevaFecha = dateFormat.format(fechaHora) + " " + timeFormat.format(hora);
            
            int confirmacion = JOptionPane.showConfirmDialog(
                this,
                "¿Reprogramar cita de " + nombrePaciente + " para " + nuevaFecha + "?",
                "Confirmar reprogramación",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
            );
            
            if (confirmacion == JOptionPane.YES_OPTION) {
                if (controlador.reprogramarCita(nombrePaciente, fechaActual, nuevaFecha)) {
                    JOptionPane.showMessageDialog(
                        this,
                        "Cita reprogramada exitosamente.",
                        "Reprogramación exitosa",
                        JOptionPane.INFORMATION_MESSAGE
                    );
                    actualizarTabla();
                } else {
                    JOptionPane.showMessageDialog(
                        this,
                        "Error al reprogramar la cita.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                this,
                "Error en el formato de fecha/hora: " + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

     
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        PanelFormulario = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        textFieldNombre = new javax.swing.JTextField();
        textFieldCedula = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        ComboMedico = new javax.swing.JComboBox<>();
        ComboEspecialidad = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        SpinnerFecha = new javax.swing.JSpinner();
        SpinnerHora = new javax.swing.JSpinner();
        BotonAgendar = new javax.swing.JButton();
        BotonReprogramar = new javax.swing.JButton();
        BotonCancelarCita = new javax.swing.JButton();
        PanelReguistros = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        ScrollReguistros = new javax.swing.JScrollPane();
        tablaUsuarios = new javax.swing.JTable();
        BotonVolver = new javax.swing.JButton();
        BotonActualizar = new javax.swing.JButton();
        BotonEliminarReguistros = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        jTabbedPane1.setBackground(new java.awt.Color(255, 255, 255));

        PanelFormulario.setBackground(new java.awt.Color(255, 255, 255));

        jPanel1.setBackground(new java.awt.Color(0, 0, 102));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 45, Short.MAX_VALUE)
        );

        jPanel2.setBackground(new java.awt.Color(0, 153, 153));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 199, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 102));
        jLabel1.setText("FORMULARIO MEDICO");

        jPanel3.setBackground(new java.awt.Color(0, 0, 102));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("INFORMACION PERSONAL");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(97, 97, 97)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 317, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, 38, Short.MAX_VALUE)
                .addContainerGap())
        );

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setText("Nombre completo");

        textFieldNombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                textFieldNombreActionPerformed(evt);
            }
        });

        textFieldCedula.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                textFieldCedulaActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel4.setText("Cedula del paciente");

        jPanel4.setBackground(new java.awt.Color(0, 0, 102));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("INFORMACION MEDICA");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(97, 97, 97)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 317, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 26, Short.MAX_VALUE)
                .addContainerGap())
        );

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel6.setText("Medico designado");

        ComboMedico.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Daniel Barragan", "Jhon Herrera" }));
        ComboMedico.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ComboMedicoActionPerformed(evt);
            }
        });

        ComboEspecialidad.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        ComboEspecialidad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ComboEspecialidadActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel7.setText("Especialidad");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel8.setText("Fecha y hora de consulta");

        BotonAgendar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        BotonAgendar.setText("AGENDAR CITA");
        BotonAgendar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BotonAgendarActionPerformed(evt);
            }
        });

        BotonReprogramar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        BotonReprogramar.setText("REPROGRAMAR CITA");
        BotonReprogramar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BotonReprogramarActionPerformed(evt);
            }
        });

        BotonCancelarCita.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        BotonCancelarCita.setText("CANCELAR CITA");
        BotonCancelarCita.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BotonCancelarCitaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout PanelFormularioLayout = new javax.swing.GroupLayout(PanelFormulario);
        PanelFormulario.setLayout(PanelFormularioLayout);
        PanelFormularioLayout.setHorizontalGroup(
            PanelFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelFormularioLayout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(PanelFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PanelFormularioLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelFormularioLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel1)
                        .addGap(31, 31, 31))))
            .addGroup(PanelFormularioLayout.createSequentialGroup()
                .addGroup(PanelFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PanelFormularioLayout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addGroup(PanelFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(PanelFormularioLayout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(textFieldNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 324, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(PanelFormularioLayout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(textFieldCedula, javax.swing.GroupLayout.PREFERRED_SIZE, 324, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(PanelFormularioLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(PanelFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap())
            .addGroup(PanelFormularioLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(PanelFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PanelFormularioLayout.createSequentialGroup()
                        .addGroup(PanelFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7))
                        .addGap(18, 18, 18)
                        .addGroup(PanelFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(ComboEspecialidad, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(ComboMedico, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(PanelFormularioLayout.createSequentialGroup()
                        .addComponent(jLabel8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(SpinnerFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(32, 32, 32)
                        .addComponent(SpinnerHora, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(PanelFormularioLayout.createSequentialGroup()
                        .addComponent(BotonAgendar, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(BotonReprogramar, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(BotonCancelarCita, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(37, Short.MAX_VALUE))
        );
        PanelFormularioLayout.setVerticalGroup(
            PanelFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelFormularioLayout.createSequentialGroup()
                .addGroup(PanelFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(PanelFormularioLayout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(6, 6, 6)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addGroup(PanelFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(textFieldNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(PanelFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(textFieldCedula, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(PanelFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(ComboMedico, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(PanelFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(ComboEspecialidad, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(PanelFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(SpinnerFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(SpinnerHora, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(31, 31, 31)
                .addGroup(PanelFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BotonAgendar, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BotonReprogramar, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BotonCancelarCita, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 57, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Formulario de pacientes", PanelFormulario);

        PanelReguistros.setBackground(new java.awt.Color(255, 255, 255));

        jPanel5.setBackground(new java.awt.Color(0, 0, 102));

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 336, Short.MAX_VALUE)
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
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
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(0, 0, 102));
        jLabel9.setText("REGISTROS MEDICOS");

        tablaUsuarios.setModel(new javax.swing.table.DefaultTableModel(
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
        ScrollReguistros.setViewportView(tablaUsuarios);

        BotonVolver.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        BotonVolver.setText("< VOLVER");
        BotonVolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BotonVolverActionPerformed(evt);
            }
        });

        BotonActualizar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        BotonActualizar.setText("ACTUALIZAR");
        BotonActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BotonActualizarActionPerformed(evt);
            }
        });

        BotonEliminarReguistros.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        BotonEliminarReguistros.setText("ELIMINAR REGUISTROS");

        javax.swing.GroupLayout PanelReguistrosLayout = new javax.swing.GroupLayout(PanelReguistros);
        PanelReguistros.setLayout(PanelReguistrosLayout);
        PanelReguistrosLayout.setHorizontalGroup(
            PanelReguistrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelReguistrosLayout.createSequentialGroup()
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(PanelReguistrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PanelReguistrosLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(PanelReguistrosLayout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addComponent(jLabel9)
                        .addGap(0, 0, Short.MAX_VALUE))))
            .addGroup(PanelReguistrosLayout.createSequentialGroup()
                .addGroup(PanelReguistrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PanelReguistrosLayout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(ScrollReguistros, javax.swing.GroupLayout.PREFERRED_SIZE, 510, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(PanelReguistrosLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(BotonVolver, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(BotonActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(25, 25, 25)
                        .addComponent(BotonEliminarReguistros)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        PanelReguistrosLayout.setVerticalGroup(
            PanelReguistrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelReguistrosLayout.createSequentialGroup()
                .addGroup(PanelReguistrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jPanel6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(PanelReguistrosLayout.createSequentialGroup()
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(6, 6, 6)))
                .addGap(18, 18, 18)
                .addComponent(ScrollReguistros, javax.swing.GroupLayout.PREFERRED_SIZE, 394, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(PanelReguistrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BotonVolver, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BotonActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BotonEliminarReguistros, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(20, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Reguistros", PanelReguistros);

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

    private void textFieldNombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_textFieldNombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_textFieldNombreActionPerformed

    private void textFieldCedulaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_textFieldCedulaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_textFieldCedulaActionPerformed

    private void BotonVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonVolverActionPerformed
        controlador.ocultarRecepcionista();
        controlador.mostrarPaginaPrincipal();
    }//GEN-LAST:event_BotonVolverActionPerformed

    private void BotonAgendarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonAgendarActionPerformed

    try {
        String cedula = textFieldCedula.getText().trim();
        String nombrePaciente = textFieldNombre.getText().trim();
        String doctor = (String) ComboMedico.getSelectedItem(); 
        Date fechaHora = (Date) SpinnerFecha.getValue();
        Date hora = (Date) SpinnerHora.getValue();
        
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm");
        
        String fechaCompleta = dateFormat.format(fechaHora) + " " + timeFormat.format(hora);
        String descripcion = "Consulta programada - Cédula: " + cedula; 
        
        // Validaciones básicas
        if (nombrePaciente.isEmpty() || cedula.isEmpty() || doctor == null) {
            JOptionPane.showMessageDialog(this, 
                "Por favor complete todos los campos obligatorios", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Validar disponibilidad del doctor
        if (!validarDisponibilidadDoctor(doctor, fechaCompleta)) {
            JOptionPane.showMessageDialog(this,
                "El doctor " + doctor + " no está disponible para " + fechaCompleta + 
                "\nPor favor seleccione otra fecha u hora (mínimo 1 hora de diferencia entre citas).",
                "Doctor No Disponible",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Resto del código existente para verificar paciente y crear cita...
        modelo.Paciente pacienteExistente = controlador.buscarPacientePorCedula(cedula);
        if (pacienteExistente == null) {
            int opcion = JOptionPane.showConfirmDialog(this,
                "El paciente con cédula " + cedula + " no está registrado.\n" +
                "¿Desea crear una cuenta para este paciente?",
                "Paciente no encontrado",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
            
            if (opcion == JOptionPane.YES_OPTION) {
                JOptionPane.showMessageDialog(this,
                    "Por favor, pida al paciente que se registre en el sistema primero.",
                    "Registro requerido",
                    JOptionPane.INFORMATION_MESSAGE);
                controlador.ocultarRecepcionista();
                controlador.mostrarPacienteLogin();
                return;
            } else {
                return;
            }
        } else {
            if (!pacienteExistente.getNombre().equalsIgnoreCase(nombrePaciente)) {
                int confirmar = JOptionPane.showConfirmDialog(this,
                    "El nombre no coincide con la cédula registrada.\n" +
                    "Cédula: " + cedula + "\n" +
                    "Nombre registrado: " + pacienteExistente.getNombre() + "\n" +
                    "Nombre ingresado: " + nombrePaciente + "\n\n" +
                    "¿Desea usar el nombre registrado?",
                    "Nombre no coincide",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);
                
                if (confirmar == JOptionPane.YES_OPTION) {
                    nombrePaciente = pacienteExistente.getNombre();
                    textFieldNombre.setText(nombrePaciente);
                } else {
                    return;
                }
            }
        }
        
        // Crear y agregar la cita
        Cita nuevaCita = new Cita(nombrePaciente, fechaCompleta, descripcion, doctor);
        controlador.agregarCita(nuevaCita); 
        actualizarTabla();
        limpiarFormulario();
        
        JOptionPane.showMessageDialog(this, 
            "Cita agendada exitosamente para: " + nombrePaciente + 
            "\nCédula: " + cedula + 
            "\nFecha: " + fechaCompleta + 
            "\nDoctor: " + doctor, 
            "Éxito", 
            JOptionPane.INFORMATION_MESSAGE);
            
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, 
            "Error al agendar la cita: " + e.getMessage(), 
            "Error", 
            JOptionPane.ERROR_MESSAGE);
    }

    }//GEN-LAST:event_BotonAgendarActionPerformed

    private void BotonReprogramarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonReprogramarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BotonReprogramarActionPerformed

    private void BotonCancelarCitaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonCancelarCitaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BotonCancelarCitaActionPerformed

    private void BotonActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonActualizarActionPerformed
        actualizarTabla();
    }//GEN-LAST:event_BotonActualizarActionPerformed

    private void ComboEspecialidadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ComboEspecialidadActionPerformed
        String especialidad = (String) ComboEspecialidad.getSelectedItem();
        if (especialidad != null) {
            cargarDoctoresPorEspecialidad(especialidad);
        }
    }//GEN-LAST:event_ComboEspecialidadActionPerformed

    private void ComboMedicoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ComboMedicoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ComboMedicoActionPerformed
 
    public static void main(String args[]) { 
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                //new Recepcionista().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BotonActualizar;
    private javax.swing.JButton BotonAgendar;
    private javax.swing.JButton BotonCancelarCita;
    private javax.swing.JButton BotonEliminarReguistros;
    private javax.swing.JButton BotonReprogramar;
    private javax.swing.JButton BotonVolver;
    private javax.swing.JComboBox<String> ComboEspecialidad;
    private javax.swing.JComboBox<String> ComboMedico;
    private javax.swing.JPanel PanelFormulario;
    private javax.swing.JPanel PanelReguistros;
    private javax.swing.JScrollPane ScrollReguistros;
    private javax.swing.JSpinner SpinnerFecha;
    private javax.swing.JSpinner SpinnerHora;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTable tablaUsuarios;
    private javax.swing.JTextField textFieldCedula;
    private javax.swing.JTextField textFieldNombre;
    // End of variables declaration//GEN-END:variables
}
