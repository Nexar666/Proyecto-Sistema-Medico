package Controlador;

import modelo.*;
import java.util.ArrayList;

public class Controlador {
    private ArrayList<Doctor> doctores;
    private ArrayList<Paciente> pacientes;
    private ArrayList<Cita> citas;
    
    // Controladores MongoDB
    private ControladorDoctorMongo controladorDoctorMongo;
    private ControladorPacienteMongo controladorPacienteMongo;
    private ControladorCitaMongo controladorCitaMongo;
    
    private ControladorPaciente controladorPaciente;
    
    private ArrayList<SuperUsuario> superUsuarios;
    private ControladorSuperUsuarioMongo controladorSuperUsuarioMongo;
    private Vista.SuperUsuarioLogin superUsuarioLogin;
    private Vista.SuperUsuarioF superUsuarioView;
    
    // Para manejar el usuario logueado
    private String doctorLogueado;
    private String pacienteLogueado;
 
    private Vista.PaginaPrincipal paginaPrincipal;
    private Vista.DoctorLogin doctorLogin;  
    private Vista.PacienteLogin pacienteLogin;
    private Vista.Recepcionista recepcionista; 
    private Vista.DoctorF doctorView;
    private Vista.PacienteF pacienteView;

    public Controlador() {
        // Inicializar controladores MongoDB
        this.controladorDoctorMongo = new ControladorDoctorMongo();
        this.controladorPacienteMongo = new ControladorPacienteMongo();
        this.controladorCitaMongo = new ControladorCitaMongo();
        
        // Cargar datos desde MongoDB
        this.doctores = controladorDoctorMongo.cargarDoctores();
        this.pacientes = controladorPacienteMongo.cargarPacientes();
        this.citas = controladorCitaMongo.cargarCitas();
        
        this.doctorLogueado = null;
        this.pacienteLogueado = null;
        
        // Si no hay datos en MongoDB, inicializar con datos de ejemplo
        if (doctores.isEmpty() && pacientes.isEmpty() && citas.isEmpty()) {
            inicializarDatos(); 
        }
        
        // Inicializar controlador de SuperUsuario
        this.controladorSuperUsuarioMongo = new ControladorSuperUsuarioMongo();
        this.superUsuarios = controladorSuperUsuarioMongo.cargarSuperUsuarios();
        
        // Crear SuperUsuario por defecto si no existe
        if (superUsuarios.isEmpty()) {
            SuperUsuario superUsuarioDefault = new SuperUsuario("admin", "admin123", "Administrador Principal", "admin@hospital.com");
            superUsuarios.add(superUsuarioDefault);
            controladorSuperUsuarioMongo.guardarSuperUsuario(superUsuarioDefault);
        }
        
        // Inicializar controlador de paciente
        this.controladorPaciente = new ControladorPaciente(this);
        
        // Inicializar vistas
        this.paginaPrincipal = new Vista.PaginaPrincipal(this);
        this.doctorLogin = new Vista.DoctorLogin(this);
        this.pacienteLogin = new Vista.PacienteLogin(this);
        this.recepcionista = new Vista.Recepcionista(this);
        this.doctorView = new Vista.DoctorF(this);
        this.pacienteView = new Vista.PacienteF(this);
        this.superUsuarioLogin = new Vista.SuperUsuarioLogin(this);
        this.superUsuarioView = new Vista.SuperUsuarioF(this);
    }
     
    
    public boolean autenticarSuperUsuario(String usuario, String contrasena) {
        for (SuperUsuario superUser : superUsuarios) {
            if (superUser.getUsuario().equals(usuario) && superUser.getContrasena().equals(contrasena)) {
                return true;
            }
        }
        return false;
    }
    
    public void mostrarSuperUsuarioLogin() {
        ocultarTodasLasVistas();
        superUsuarioLogin.setVisible(true);
        superUsuarioLogin.setLocationRelativeTo(null);
    }

    public void mostrarSuperUsuario() {
        ocultarTodasLasVistas();
        superUsuarioView.setVisible(true);
        superUsuarioView.setLocationRelativeTo(null);
    }
    
    public void ocultarSuperUsuarioLogin() {
        superUsuarioLogin.setVisible(false);
    }

    public void ocultarSuperUsuario() {
        superUsuarioView.setVisible(false);
    }

    
    private void inicializarDatos() {
        // Crear doctores
        Doctor doctor1 = new Doctor("Daniel Barragan", "Cardiología", "dbarragan", "doctor123", true);
        Doctor doctor2 = new Doctor("Jhon Herrera", "Pediatría", "jherrera", "doctor456", true);
        
        doctores.add(doctor1);
        doctores.add(doctor2);
        
        // Guardar en MongoDB
        controladorDoctorMongo.guardarDoctor(doctor1);
        controladorDoctorMongo.guardarDoctor(doctor2);
        
        // pacientes de ejemplo
        Paciente paciente1 = new Paciente("Juan Pérez", "12345678", "Masculino", "555-1234", "juan", "clave123");
        Paciente paciente2 = new Paciente("María García", "87654321", "Femenino", "555-5678", "maria", "clave456");
        Paciente paciente3 = new Paciente("Carlos López", "11223344", "Masculino", "555-9012", "carlos", "clave789");
        
        pacientes.add(paciente1);
        pacientes.add(paciente2);
        pacientes.add(paciente3);
        
        // Guardar en MongoDB
        controladorPacienteMongo.guardarPaciente(paciente1);
        controladorPacienteMongo.guardarPaciente(paciente2);
        controladorPacienteMongo.guardarPaciente(paciente3);
        
        // citas de ejemplo
        Cita cita1 = new Cita("Juan Pérez", "15/01/2024 10:00", "Consulta de rutina", "Daniel Barragan");
        Cita cita2 = new Cita("María García", "16/01/2024 11:00", "Control pediátrico", "Jhon Herrera");
        Cita cita3 = new Cita("Carlos López", "17/01/2024 09:00", "Revisión cardiaca", "Daniel Barragan");
        Cita cita4 = new Cita("Juan Pérez", "18/01/2024 14:00", "Seguimiento tratamiento", "Jhon Herrera");
        
        citas.add(cita1);
        citas.add(cita2);
        citas.add(cita3);
        citas.add(cita4);
        
        // Guardar en MongoDB
        controladorCitaMongo.guardarCita(cita1);
        controladorCitaMongo.guardarCita(cita2);
        controladorCitaMongo.guardarCita(cita3);
        controladorCitaMongo.guardarCita(cita4);
    }

    // Métodos de autenticación
    public boolean autenticarDoctor(String usuario, String contrasena) {
        for (Doctor doctor : doctores) {
            if (doctor.getUsuario().equals(usuario) && doctor.getContrasena().equals(contrasena)) {
                this.doctorLogueado = usuario;
                return true;
            }
        }
        return false;
    }

    public boolean autenticarPaciente(String usuario, String contrasena) {
        for (Paciente paciente : pacientes) {
            if (paciente.getUsuario().equals(usuario) && paciente.getContrasena().equals(contrasena)) {
                this.pacienteLogueado = paciente.getCedula(); // Guardar la cédula, no el usuario
                return true;
            }
        }
        return false;
    }

    // Métodos para obtener datos
    public ArrayList<Cita> getCitasPorDoctor(String nombreDoctor) {
        ArrayList<Cita> citasDoctor = new ArrayList<>();
        for (Cita cita : citas) {
            if (cita.getDoctorAsignado().equals(nombreDoctor)) {
                citasDoctor.add(cita);
            }
        }
        return citasDoctor;
    }

    public ArrayList<Doctor> getDoctores() {
        return new ArrayList<>(doctores);
    }

    public ArrayList<Paciente> getPacientes() {
        return new ArrayList<>(pacientes);
    }

    public ArrayList<Cita> getCitas() {
        return new ArrayList<>(citas);
    }

    // Métodos para gestión de citas
    public void agregarCita(Cita cita) {
        citas.add(cita); 
        // Guardar en MongoDB
        controladorCitaMongo.guardarCita(cita);
        
        for (Doctor doctor : doctores) {
            if (doctor.getNombre().equals(cita.getDoctorAsignado())) {
                doctor.agregarCita(cita);
                break;
            }
        }
    }

    public boolean eliminarCita(String nombrePaciente, String fecha) {
        for (int i = 0; i < citas.size(); i++) {
            Cita cita = citas.get(i);
            if (cita.getNombrePaciente().equals(nombrePaciente) && cita.getFecha().equals(fecha)) {
                citas.remove(i);
                // Eliminar de MongoDB
                controladorCitaMongo.eliminarCita(nombrePaciente, fecha);
                
                // También eliminar la cita del doctor correspondiente
                for (Doctor doctor : doctores) {
                    if (doctor.getNombre().equals(cita.getDoctorAsignado())) {
                        doctor.getListaCitas().remove(cita);
                        break;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public boolean reprogramarCita(String nombrePaciente, String fechaActual, String nuevaFecha) {
        for (Cita cita : citas) {
            if (cita.getNombrePaciente().equals(nombrePaciente) && cita.getFecha().equals(fechaActual)) {
                cita.setFecha(nuevaFecha);
                // Actualizar en MongoDB
                controladorCitaMongo.reprogramarCita(nombrePaciente, fechaActual, nuevaFecha);
                return true;
            }
        }
        return false;
    }

    public Paciente buscarPacientePorCedula(String cedula) {
        for (Paciente paciente : pacientes) {
            if (paciente.getCedula().equals(cedula)) {
                return paciente;
            }
        }
        return null;
    }

    // Métodos para navegación entre vistas
    public void mostrarPaginaPrincipal() {
        ocultarTodasLasVistas();
        paginaPrincipal.setVisible(true);
        paginaPrincipal.setLocationRelativeTo(null);
    }

    public void mostrarDoctorLogin() {
        ocultarTodasLasVistas();
        doctorLogin.setVisible(true);
        doctorLogin.setLocationRelativeTo(null);
    }

    public void mostrarPacienteLogin() {
        ocultarTodasLasVistas();
        pacienteLogin.setVisible(true);
        pacienteLogin.setLocationRelativeTo(null);
    }

    public void mostrarRecepcionista() {
        ocultarTodasLasVistas();
        recepcionista.setVisible(true);
        recepcionista.setLocationRelativeTo(null);
    }

    public void mostrarDoctorView() {
        ocultarTodasLasVistas();
        doctorView.setVisible(true);
        doctorView.setLocationRelativeTo(null);
    }

    public void mostrarPacienteView() {
        ocultarTodasLasVistas();
        pacienteView.actualizarVista();  
        pacienteView.setVisible(true);
        pacienteView.setLocationRelativeTo(null);
    }
    
    public void ocultarPaginaPrincipal() {
        paginaPrincipal.setVisible(false);
    }

    public void ocultarDoctorLogin() {
        doctorLogin.setVisible(false);
    }

    public void ocultarPacienteLogin() {
        pacienteLogin.setVisible(false);
    }

    public void ocultarRecepcionista() {
        recepcionista.setVisible(false);
    }

    public void ocultarDoctorView() {
        doctorView.setVisible(false);
    }

    public void ocultarPacienteView() {
        pacienteView.setVisible(false);
    }

    private void ocultarTodasLasVistas() {
        paginaPrincipal.setVisible(false);
        doctorLogin.setVisible(false);
        pacienteLogin.setVisible(false);
        recepcionista.setVisible(false);
        doctorView.setVisible(false);
        pacienteView.setVisible(false);
        superUsuarioLogin.setVisible(false);
        superUsuarioView.setVisible(false);
    }

    public void iniciarAplicacion() {
        mostrarPaginaPrincipal();
    }

    // Métodos auxiliares para obtener información específica
    public String getNombreDoctorPorUsuario(String usuario) {
        for (Doctor doctor : doctores) {
            if (doctor.getUsuario().equals(usuario)) {
                return doctor.getNombre();
            }
        }
        return null;
    }

    public String getNombrePacientePorCedula(String cedula) {
        for (Paciente paciente : pacientes) {
            if (paciente.getCedula().equals(cedula)) {
                return paciente.getNombre();
            }
        }
        return null;
    }

    public ArrayList<String> getEspecialidades() {
    return controladorDoctorMongo.getEspecialidadesUnicas();
}

public ArrayList<String> getDoctoresPorEspecialidad(String especialidad) {
    return controladorDoctorMongo.getDoctoresPorEspecialidad(especialidad);
}
     
    public Doctor getDoctorPorNombre(String nombre) {
        for (Doctor doctor : doctores) {
            if (doctor.getNombre().equals(nombre)) {
                return doctor;
            }
        }
        return null;
    }

    public boolean existePacienteConCedula(String cedula) {
        for (Paciente paciente : pacientes) {
            if (paciente.getCedula().equals(cedula)) {
                return true;
            }
        }
        return false;
    }
    
    // Nuevos métodos agregados
    public boolean agregarPaciente(Paciente paciente) {
        // Verificar si ya existe un paciente con la misma cédula
        for (Paciente p : pacientes) {
            if (p.getCedula().equals(paciente.getCedula())) {
                return false; // Ya existe un paciente con esa cédula
            }
        }
        pacientes.add(paciente);
        // Guardar en MongoDB
        controladorPacienteMongo.guardarPaciente(paciente);
        return true;
    }

    public void actualizarDescripcionCita(String nombrePaciente, String fecha, String nuevaDescripcion) {
        for (Cita cita : citas) {
            if (cita.getNombrePaciente().equals(nombrePaciente) && cita.getFecha().equals(fecha)) {
                cita.setDescripcion(nuevaDescripcion);
                // Actualizar en MongoDB
                controladorCitaMongo.actualizarDescripcionCita(nombrePaciente, fecha, nuevaDescripcion);
                break;
            }
        }
    }
    
    // Métodos para manejar usuario logueado
    public void setDoctorLogueado(String usuario) {
        this.doctorLogueado = usuario;
    }
    
    public void setPacienteLogueado(String cedula) {
        this.pacienteLogueado = cedula;
    }
    
    public String getNombreDoctorLogueado() {
        for (Doctor doctor : doctores) {
            if (doctor.getUsuario().equals(doctorLogueado)) {
                return doctor.getNombre();
            }
        }
        return null;
    }
    
    public Paciente buscarPacientePorNombre(String nombre) {
        for (Paciente paciente : pacientes) {
            if (paciente.getNombre().equals(nombre)) {
                return paciente;
            }
        }
        return null;
    }

    public String getNombrePacienteLogueado() {
        for (Paciente paciente : pacientes) {
            if (paciente.getCedula().equals(pacienteLogueado)) {
                return paciente.getNombre();
            }
        }
        return null;
    }
    
    public void limpiarCitas() {
        citas.clear(); 
        // Limpiar en MongoDB
        controladorCitaMongo.eliminarTodasLasCitas();
        
        for (Doctor doctor : doctores) {
            doctor.getListaCitas().clear();
        }
    }

    public boolean pacienteExiste(String cedula) {
        return buscarPacientePorCedula(cedula) != null;
    }

    // Método para actualizar datos de paciente (usado en PacienteF)
    public void actualizarPaciente(Paciente pacienteActualizado) {
        for (int i = 0; i < pacientes.size(); i++) {
            if (pacientes.get(i).getCedula().equals(pacienteActualizado.getCedula())) {
                pacientes.set(i, pacienteActualizado);
                // Actualizar en MongoDB
                controladorPacienteMongo.actualizarPaciente(pacienteActualizado);
                break;
            }
        }
    }

    // Métodos para verificar conexión MongoDB (opcional)
    public boolean isMongoDBConectado() {
        try {
            return ConexionMongo.getInstancia().isConectado();
        } catch (Exception e) {
            return false;
        }
    }

    // Método para obtener estadísticas (opcional)
    public String getEstadisticas() {
        return String.format(
            "Doctores: %d, Pacientes: %d, Citas: %d, MongoDB: %s",
            doctores.size(),
            pacientes.size(),
            citas.size(),
            isMongoDBConectado() ? "Conectado" : "Desconectado"
        );
    }
    
    public ControladorPaciente getControladorPaciente(){
        return controladorPaciente;
    }
    
    public String getPacienteLogueado() {
    return pacienteLogueado;
}
     
public boolean agregarDoctor(Doctor doctor) { 
    // Verificar si ya existe un doctor con el mismo usuario
    for (Doctor d : doctores) {
        if (d.getUsuario().equals(doctor.getUsuario())) {
            return false;
        }
    }
    doctores.add(doctor);
    // Guardar en MongoDB
    controladorDoctorMongo.guardarDoctor(doctor);
    return true;
}

public boolean eliminarDoctor(String usuario) {
    for (int i = 0; i < doctores.size(); i++) {
        if (doctores.get(i).getUsuario().equals(usuario)) {
            // Eliminar citas asociadas a este doctor
            String nombreDoctor = doctores.get(i).getNombre();
            eliminarCitasPorDoctor(nombreDoctor);
            
            doctores.remove(i);
            // Eliminar de MongoDB
            controladorDoctorMongo.eliminarDoctorPorUsuario(usuario);
            return true;
        }
    }
    return false;
}

public boolean eliminarPaciente(String cedula) {
    for (int i = 0; i < pacientes.size(); i++) {
        if (pacientes.get(i).getCedula().equals(cedula)) { 
            String nombrePaciente = pacientes.get(i).getNombre();
            eliminarCitasPorPaciente(nombrePaciente);
            
            pacientes.remove(i); 
            controladorPacienteMongo.eliminarPacientePorCedula(cedula);
            return true;
        }
    }
    return false;
}

private void eliminarCitasPorDoctor(String nombreDoctor) {
    ArrayList<Cita> citasAEliminar = new ArrayList<>();
    for (Cita cita : citas) {
        if (cita.getDoctorAsignado().equals(nombreDoctor)) {
            citasAEliminar.add(cita);
        }
    }
    for (Cita cita : citasAEliminar) {
        eliminarCita(cita.getNombrePaciente(), cita.getFecha());
    }
}

private void eliminarCitasPorPaciente(String nombrePaciente) {
    ArrayList<Cita> citasAEliminar = new ArrayList<>();
    for (Cita cita : citas) {
        if (cita.getNombrePaciente().equals(nombrePaciente)) {
            citasAEliminar.add(cita);
        }
    }
    for (Cita cita : citasAEliminar) {
        eliminarCita(cita.getNombrePaciente(), cita.getFecha());
    }
}

    public void limpiarTodosLosDatos() { 
        doctores.clear();
        pacientes.clear();
        citas.clear();
     
        controladorDoctorMongo.eliminarTodosLosDoctores();
        controladorPacienteMongo.eliminarTodosLosPacientes();
        controladorCitaMongo.eliminarTodasLasCitas(); 
        inicializarDatos();
    }
    
    public void actualizarVistas() {
    // Si hay una instancia de Recepcionista visible, actualizarla
    if (recepcionista != null && recepcionista.isVisible()) {
        recepcionista.actualizarDoctoresYEspecialidades();
    }
    // Si hay una instancia de SuperUsuario visible, actualizarla
    if (superUsuarioView != null && superUsuarioView.isVisible()) {
        // El SuperUsuarioF ya tiene métodos para actualizar
    }
}
    
    public ArrayList<Cita> getCitasPorPaciente(String nombrePaciente) {
    ArrayList<Cita> citasPaciente = new ArrayList<>();
    for (Cita cita : citas) {
        if (cita.getNombrePaciente().equals(nombrePaciente)) {
            citasPaciente.add(cita);
        }
    }
    return citasPaciente;
}
    
}