package Vista;

import Controlador.Controlador;
import modelo.Doctor;
import modelo.Paciente;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class SuperUsuarioF extends javax.swing.JFrame {

    private Controlador controlador;
    private DefaultTableModel modeloTablaDoctores;
    private DefaultTableModel modeloTablaPacientes;
    private DefaultTableModel modeloTablaCitas;

    public SuperUsuarioF(Controlador controlador) {
        this.controlador = controlador;
        initComponents();
        configurarTablas();
        cargarDatos();
        setLocationRelativeTo(null);
    }

    private void configurarTablas() {
        // Configurar tabla de doctores
        modeloTablaDoctores = new DefaultTableModel();
        modeloTablaDoctores.addColumn("Nombre");
        modeloTablaDoctores.addColumn("Especialidad");
        modeloTablaDoctores.addColumn("Usuario");
        modeloTablaDoctores.addColumn("Disponible");
        tablaDoctores.setModel(modeloTablaDoctores);

        // Configurar tabla de pacientes
        modeloTablaPacientes = new DefaultTableModel();
        modeloTablaPacientes.addColumn("Nombre");
        modeloTablaPacientes.addColumn("Cédula");
        modeloTablaPacientes.addColumn("Género");
        modeloTablaPacientes.addColumn("Teléfono");
        modeloTablaPacientes.addColumn("Usuario");
        tablaPacientes.setModel(modeloTablaPacientes);

        // Configurar tabla de citas
        modeloTablaCitas = new DefaultTableModel();
        modeloTablaCitas.addColumn("Paciente");
        modeloTablaCitas.addColumn("Doctor");
        modeloTablaCitas.addColumn("Fecha");
        modeloTablaCitas.addColumn("Descripción");
        tablaCitas.setModel(modeloTablaCitas);
    }

    private void cargarDatos() {
        cargarDoctores();
        cargarPacientes();
        cargarCitas();
        actualizarEstadisticas();
    }

    private void cargarDoctores() {
        modeloTablaDoctores.setRowCount(0);
        controlador.getDoctores().forEach(doctor -> {
            modeloTablaDoctores.addRow(new Object[]{
                doctor.getNombre(),
                doctor.getEspecialidad(),
                doctor.getUsuario(),
                doctor.isDisponible() ? "Sí" : "No"
            });
        });
    }

    private void cargarPacientes() {
        modeloTablaPacientes.setRowCount(0);
        controlador.getPacientes().forEach(paciente -> {
            modeloTablaPacientes.addRow(new Object[]{
                paciente.getNombre(),
                paciente.getCedula(),
                paciente.getGenero(),
                paciente.getNumeroTelefono(),
                paciente.getUsuario()
            });
        });
    }

    private void cargarCitas() {
        modeloTablaCitas.setRowCount(0);
        controlador.getCitas().forEach(cita -> {
            modeloTablaCitas.addRow(new Object[]{
                cita.getNombrePaciente(),
                cita.getDoctorAsignado(),
                cita.getFecha(),
                cita.getDescripcion()
            });
        });
    }

    private void actualizarEstadisticas() {
        lblTotalDoctores.setText("Total Doctores: " + controlador.getDoctores().size());
        lblTotalPacientes.setText("Total Pacientes: " + controlador.getPacientes().size());
        lblTotalCitas.setText("Total Citas: " + controlador.getCitas().size());
        lblEstadoBD.setText("MongoDB: " + (controlador.isMongoDBConectado() ? "Conectado" : "Desconectado"));
    }

    private void agregarDoctor() {
    JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));
    
    JTextField txtNombre = new JTextField();
    JTextField txtEspecialidad = new JTextField();
    JTextField txtUsuario = new JTextField();
    JPasswordField txtContrasena = new JPasswordField();
    JCheckBox chkDisponible = new JCheckBox("Disponible", true);
    
    panel.add(new JLabel("Nombre:"));
    panel.add(txtNombre);
    panel.add(new JLabel("Especialidad:"));
    panel.add(txtEspecialidad);
    panel.add(new JLabel("Usuario:"));
    panel.add(txtUsuario);
    panel.add(new JLabel("Contraseña:"));
    panel.add(txtContrasena);
    panel.add(new JLabel("Disponible:"));
    panel.add(chkDisponible);
    
    int result = JOptionPane.showConfirmDialog(this, panel, 
        "Agregar Nuevo Doctor", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
    
    if (result == JOptionPane.OK_OPTION) {
        String nombre = txtNombre.getText().trim();
        String especialidad = txtEspecialidad.getText().trim();
        String usuario = txtUsuario.getText().trim();
        String contrasena = new String(txtContrasena.getPassword());
        
        if (nombre.isEmpty() || especialidad.isEmpty() || usuario.isEmpty() || contrasena.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        Doctor nuevoDoctor = new Doctor(nombre, especialidad, usuario, contrasena, chkDisponible.isSelected());
        
        if (controlador.agregarDoctor(nuevoDoctor)) {
            JOptionPane.showMessageDialog(this, "Doctor agregado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            cargarDoctores();
            actualizarEstadisticas();
            
            // Notificar al controlador para que actualice las vistas
            controlador.actualizarVistas();
        } else {
            JOptionPane.showMessageDialog(this, "Ya existe un doctor con ese usuario", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}

    private void agregarPaciente() {
        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));
        
        JTextField txtNombre = new JTextField();
        JTextField txtCedula = new JTextField();
        JComboBox<String> cmbGenero = new JComboBox<>(new String[]{"Masculino", "Femenino", "Otro"});
        JTextField txtTelefono = new JTextField();
        JTextField txtUsuario = new JTextField();
        JPasswordField txtContrasena = new JPasswordField();
        
        panel.add(new JLabel("Nombre:"));
        panel.add(txtNombre);
        panel.add(new JLabel("Cédula:"));
        panel.add(txtCedula);
        panel.add(new JLabel("Género:"));
        panel.add(cmbGenero);
        panel.add(new JLabel("Teléfono:"));
        panel.add(txtTelefono);
        panel.add(new JLabel("Usuario:"));
        panel.add(txtUsuario);
        panel.add(new JLabel("Contraseña:"));
        panel.add(txtContrasena);
        
        int result = JOptionPane.showConfirmDialog(this, panel, 
            "Agregar Nuevo Paciente", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        
        if (result == JOptionPane.OK_OPTION) {
            String nombre = txtNombre.getText().trim();
            String cedula = txtCedula.getText().trim();
            String genero = (String) cmbGenero.getSelectedItem();
            String telefono = txtTelefono.getText().trim();
            String usuario = txtUsuario.getText().trim();
            String contrasena = new String(txtContrasena.getPassword());
            
            if (nombre.isEmpty() || cedula.isEmpty() || usuario.isEmpty() || contrasena.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            Paciente nuevoPaciente = new Paciente(nombre, cedula, genero, telefono, usuario, contrasena);
            
            if (controlador.agregarPaciente(nuevoPaciente)) {
                JOptionPane.showMessageDialog(this, "Paciente agregado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                cargarPacientes();
                actualizarEstadisticas();
            } else {
                JOptionPane.showMessageDialog(this, "Ya existe un paciente con esa cédula", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void eliminarDoctor() {
    int fila = tablaDoctores.getSelectedRow();
    if (fila == -1) {
        JOptionPane.showMessageDialog(this, "Seleccione un doctor para eliminar", "Error", JOptionPane.WARNING_MESSAGE);
        return;
    }

    String usuarioDoctor = (String) tablaDoctores.getValueAt(fila, 2);
    String nombreDoctor = (String) tablaDoctores.getValueAt(fila, 0);
    
    int confirmacion = JOptionPane.showConfirmDialog(this, 
        "¿Está seguro de eliminar al doctor: " + nombreDoctor + "?\nEsta acción también eliminará todas sus citas.", 
        "Confirmar Eliminación", 
        JOptionPane.YES_NO_OPTION,
        JOptionPane.WARNING_MESSAGE);

    if (confirmacion == JOptionPane.YES_OPTION) {
        if (controlador.eliminarDoctor(usuarioDoctor)) {
            JOptionPane.showMessageDialog(this, "Doctor eliminado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            cargarDoctores();
            cargarCitas();
            actualizarEstadisticas();
            
            // Notificar al controlador para que actualice las vistas
            controlador.actualizarVistas();
        } else {
            JOptionPane.showMessageDialog(this, "Error al eliminar el doctor", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}

    private void eliminarPaciente() {
        int fila = tablaPacientes.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un paciente para eliminar", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String cedulaPaciente = (String) tablaPacientes.getValueAt(fila, 1);
        String nombrePaciente = (String) tablaPacientes.getValueAt(fila, 0);
        
        int confirmacion = JOptionPane.showConfirmDialog(this, 
            "¿Está seguro de eliminar al paciente: " + nombrePaciente + "?\nEsta acción también eliminará todas sus citas.", 
            "Confirmar Eliminación", 
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);

        if (confirmacion == JOptionPane.YES_OPTION) {
            if (controlador.eliminarPaciente(cedulaPaciente)) {
                JOptionPane.showMessageDialog(this, "Paciente eliminado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                cargarPacientes();
                cargarCitas();
                actualizarEstadisticas();
            } else {
                JOptionPane.showMessageDialog(this, "Error al eliminar el paciente", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void eliminarCita() {
        int fila = tablaCitas.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una cita para eliminar", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String paciente = (String) tablaCitas.getValueAt(fila, 0);
        String fecha = (String) tablaCitas.getValueAt(fila, 2);
        
        int confirmacion = JOptionPane.showConfirmDialog(this, 
            "¿Está seguro de eliminar la cita de " + paciente + " para " + fecha + "?", 
            "Confirmar Eliminación", 
            JOptionPane.YES_NO_OPTION);

        if (confirmacion == JOptionPane.YES_OPTION) {
            if (controlador.eliminarCita(paciente, fecha)) {
                JOptionPane.showMessageDialog(this, "Cita eliminada exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                cargarCitas();
                actualizarEstadisticas();
            } else {
                JOptionPane.showMessageDialog(this, "Error al eliminar la cita", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void volverAPaginaPrincipal() {
        controlador.ocultarSuperUsuario();
        controlador.mostrarPaginaPrincipal();
    }

    private void limpiarBaseDatos() {
        int confirmacion = JOptionPane.showConfirmDialog(this, 
            "¿ESTÁ SEGURO DE LIMPIAR TODA LA BASE DE DATOS?\n\nEsta acción:" +
            "\n• Eliminará TODOS los doctores" +
            "\n• Eliminará TODOS los pacientes" + 
            "\n• Eliminará TODAS las citas" +
            "\n• Creará datos de ejemplo\n\nEsta acción no se puede deshacer.", 
            "CONFIRMAR LIMPIEZA TOTAL", 
            JOptionPane.YES_NO_OPTION, 
            JOptionPane.WARNING_MESSAGE);

        if (confirmacion == JOptionPane.YES_OPTION) {
            controlador.limpiarTodosLosDatos();
            JOptionPane.showMessageDialog(this, 
                "Base de datos limpiada y reinicializada exitosamente\n\nSe han creado:" +
                "\n• 2 doctores de ejemplo" +
                "\n• 3 pacientes de ejemplo" +
                "\n• 4 citas de ejemplo", 
                "Éxito", 
                JOptionPane.INFORMATION_MESSAGE);
            cargarDatos();
        }
    }

    private void exportarDatos() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Exportar datos del sistema");
        
        if (fileChooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            // Aquí implementarías la lógica de exportación
            JOptionPane.showMessageDialog(this, 
                "Funcionalidad de exportación en desarrollo\n\nSe exportarían:" +
                "\n• " + controlador.getDoctores().size() + " doctores" +
                "\n• " + controlador.getPacientes().size() + " pacientes" +
                "\n• " + controlador.getCitas().size() + " citas", 
                "Exportar Datos", 
                JOptionPane.INFORMATION_MESSAGE);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        panelDoctores = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaDoctores = new javax.swing.JTable();
        btnEliminarDoctor = new javax.swing.JButton();
        btnAgregarDoctor = new javax.swing.JButton();
        panelPacientes = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tablaPacientes = new javax.swing.JTable();
        btnEliminarPaciente = new javax.swing.JButton();
        btnAgregarPaciente = new javax.swing.JButton();
        panelCitas = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tablaCitas = new javax.swing.JTable();
        btnEliminarCita = new javax.swing.JButton();
        panelEstadisticas = new javax.swing.JPanel();
        lblTotalDoctores = new javax.swing.JLabel();
        lblTotalPacientes = new javax.swing.JLabel();
        lblTotalCitas = new javax.swing.JLabel();
        lblEstadoBD = new javax.swing.JLabel();
        btnLimpiarBD = new javax.swing.JButton();
        btnExportarDatos = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Panel de SuperUsuario");

        tablaDoctores.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tablaDoctores);

        btnEliminarDoctor.setText("Eliminar Doctor Seleccionado");
        btnEliminarDoctor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarDoctorActionPerformed(evt);
            }
        });

        btnAgregarDoctor.setText("Agregar Nuevo Doctor");
        btnAgregarDoctor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarDoctorActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelDoctoresLayout = new javax.swing.GroupLayout(panelDoctores);
        panelDoctores.setLayout(panelDoctoresLayout);
        panelDoctoresLayout.setHorizontalGroup(
            panelDoctoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelDoctoresLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelDoctoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 688, Short.MAX_VALUE)
                    .addGroup(panelDoctoresLayout.createSequentialGroup()
                        .addComponent(btnAgregarDoctor)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnEliminarDoctor)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        panelDoctoresLayout.setVerticalGroup(
            panelDoctoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelDoctoresLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelDoctoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnEliminarDoctor)
                    .addComponent(btnAgregarDoctor))
                .addContainerGap(21, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Gestión de Doctores", panelDoctores);

        tablaPacientes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4", "Title 5"
            }
        ));
        jScrollPane2.setViewportView(tablaPacientes);

        btnEliminarPaciente.setText("Eliminar Paciente Seleccionado");
        btnEliminarPaciente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarPacienteActionPerformed(evt);
            }
        });

        btnAgregarPaciente.setText("Agregar Nuevo Paciente");
        btnAgregarPaciente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarPacienteActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelPacientesLayout = new javax.swing.GroupLayout(panelPacientes);
        panelPacientes.setLayout(panelPacientesLayout);
        panelPacientesLayout.setHorizontalGroup(
            panelPacientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelPacientesLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelPacientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 688, Short.MAX_VALUE)
                    .addGroup(panelPacientesLayout.createSequentialGroup()
                        .addComponent(btnAgregarPaciente)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnEliminarPaciente)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        panelPacientesLayout.setVerticalGroup(
            panelPacientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelPacientesLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelPacientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnEliminarPaciente)
                    .addComponent(btnAgregarPaciente))
                .addContainerGap(21, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Gestión de Pacientes", panelPacientes);

        tablaCitas.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane3.setViewportView(tablaCitas);

        btnEliminarCita.setText("Eliminar Cita Seleccionada");
        btnEliminarCita.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarCitaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelCitasLayout = new javax.swing.GroupLayout(panelCitas);
        panelCitas.setLayout(panelCitasLayout);
        panelCitasLayout.setHorizontalGroup(
            panelCitasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelCitasLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelCitasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 688, Short.MAX_VALUE)
                    .addGroup(panelCitasLayout.createSequentialGroup()
                        .addComponent(btnEliminarCita)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        panelCitasLayout.setVerticalGroup(
            panelCitasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelCitasLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnEliminarCita)
                .addContainerGap(21, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Gestión de Citas", panelCitas);

        lblTotalDoctores.setText("Total Doctores: 0");

        lblTotalPacientes.setText("Total Pacientes: 0");

        lblTotalCitas.setText("Total Citas: 0");

        lblEstadoBD.setText("MongoDB: Desconectado");

        btnLimpiarBD.setBackground(new java.awt.Color(255, 51, 51));
        btnLimpiarBD.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnLimpiarBD.setForeground(new java.awt.Color(255, 255, 255));
        btnLimpiarBD.setText("LIMPIAR BASE DE DATOS");
        btnLimpiarBD.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarBDActionPerformed(evt);
            }
        });

        btnExportarDatos.setBackground(new java.awt.Color(51, 102, 255));
        btnExportarDatos.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnExportarDatos.setForeground(new java.awt.Color(255, 255, 255));
        btnExportarDatos.setText("EXPORTAR DATOS");
        btnExportarDatos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExportarDatosActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelEstadisticasLayout = new javax.swing.GroupLayout(panelEstadisticas);
        panelEstadisticas.setLayout(panelEstadisticasLayout);
        panelEstadisticasLayout.setHorizontalGroup(
            panelEstadisticasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelEstadisticasLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelEstadisticasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTotalDoctores)
                    .addComponent(lblTotalPacientes)
                    .addComponent(lblTotalCitas)
                    .addComponent(lblEstadoBD)
                    .addComponent(btnLimpiarBD, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnExportarDatos, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(498, Short.MAX_VALUE))
        );
        panelEstadisticasLayout.setVerticalGroup(
            panelEstadisticasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelEstadisticasLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTotalDoctores)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTotalPacientes)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTotalCitas)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblEstadoBD)
                .addGap(18, 18, 18)
                .addComponent(btnLimpiarBD, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnExportarDatos, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(267, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Estadísticas y Sistema", panelEstadisticas);

        btnVolver.setText("Volver al Menú Principal");
        btnVolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVolverActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setText("PANEL DE SUPERUSUARIO - CONTROL TOTAL DEL SISTEMA");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jTabbedPane1)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnVolver)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnVolver)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnEliminarDoctorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarDoctorActionPerformed
        eliminarDoctor();
    }//GEN-LAST:event_btnEliminarDoctorActionPerformed

    private void btnEliminarPacienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarPacienteActionPerformed
        eliminarPaciente();
    }//GEN-LAST:event_btnEliminarPacienteActionPerformed

    private void btnEliminarCitaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarCitaActionPerformed
        eliminarCita();
    }//GEN-LAST:event_btnEliminarCitaActionPerformed

    private void btnLimpiarBDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarBDActionPerformed
        limpiarBaseDatos();
    }//GEN-LAST:event_btnLimpiarBDActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        volverAPaginaPrincipal();
    }//GEN-LAST:event_btnVolverActionPerformed

    private void btnAgregarDoctorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarDoctorActionPerformed
        agregarDoctor();
    }//GEN-LAST:event_btnAgregarDoctorActionPerformed

    private void btnAgregarPacienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarPacienteActionPerformed
        agregarPaciente();
    }//GEN-LAST:event_btnAgregarPacienteActionPerformed

    private void btnExportarDatosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExportarDatosActionPerformed
        exportarDatos();
    }//GEN-LAST:event_btnExportarDatosActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregarDoctor;
    private javax.swing.JButton btnAgregarPaciente;
    private javax.swing.JButton btnEliminarCita;
    private javax.swing.JButton btnEliminarDoctor;
    private javax.swing.JButton btnEliminarPaciente;
    private javax.swing.JButton btnExportarDatos;
    private javax.swing.JButton btnLimpiarBD;
    private javax.swing.JButton btnVolver;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JLabel lblEstadoBD;
    private javax.swing.JLabel lblTotalCitas;
    private javax.swing.JLabel lblTotalDoctores;
    private javax.swing.JLabel lblTotalPacientes;
    private javax.swing.JPanel panelCitas;
    private javax.swing.JPanel panelDoctores;
    private javax.swing.JPanel panelEstadisticas;
    private javax.swing.JPanel panelPacientes;
    private javax.swing.JTable tablaCitas;
    private javax.swing.JTable tablaDoctores;
    private javax.swing.JTable tablaPacientes;
    // End of variables declaration//GEN-END:variables
}