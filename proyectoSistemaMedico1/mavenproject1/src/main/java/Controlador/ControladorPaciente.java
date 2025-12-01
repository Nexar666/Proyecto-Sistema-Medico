package Controlador;

import modelo.Paciente;
import modelo.Cita;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class ControladorPaciente {
    private Controlador controladorPrincipal;

    public ControladorPaciente(Controlador controladorPrincipal) {
        this.controladorPrincipal = controladorPrincipal;
    }

    public Paciente getPacienteLogueado() {
        String cedulaPaciente = controladorPrincipal.getPacienteLogueado();
        if (cedulaPaciente != null) {
            return controladorPrincipal.buscarPacientePorCedula(cedulaPaciente);
        }
        return null;
    }

    public String[] obtenerDatosPaciente() {
        Paciente paciente = getPacienteLogueado();
        if (paciente != null) {
            return new String[]{
                paciente.getNombre(),
                paciente.getCedula(),
                paciente.getGenero(),
                paciente.getNumeroTelefono()
            };
        }
        return null;
    }

    public ArrayList<Object[]> obtenerCitasPaciente() {
    ArrayList<Object[]> citasData = new ArrayList<>();
    Paciente paciente = getPacienteLogueado();
    
    if (paciente != null) {
        // Cambiar: buscar citas por nombre del paciente logueado
        ArrayList<Cita> citas = controladorPrincipal.getCitasPorPaciente(paciente.getNombre());
        for (Cita cita : citas) {
            citasData.add(new Object[]{
                cita.getFecha(),
                cita.getDoctorAsignado(),
                cita.getDescripcion()
            });
        }
    }
    
    return citasData;
}

    public int getCantidadCitas() {
        Paciente paciente = getPacienteLogueado();
        if (paciente != null) {
            return controladorPrincipal.getCitasPorPaciente(paciente.getNombre()).size();
        }
        return 0;
    }

    public boolean editarDatosPaciente(String nuevoNombre, String nuevoTelefono, String nuevoGenero) {
        Paciente paciente = getPacienteLogueado();
        if (paciente != null) {
            // Validar datos
            if (nuevoNombre == null || nuevoNombre.trim().isEmpty()) {
                return false;
            }
            if (nuevoTelefono == null || nuevoTelefono.trim().isEmpty()) {
                return false;
            }
            if (nuevoGenero == null) {
                return false;
            }

            // Actualizar datos
            paciente.setNombre(nuevoNombre.trim());
            paciente.setNumeroTelefono(nuevoTelefono.trim());
            paciente.setGenero(nuevoGenero);

            // Actualizar en el controlador principal
            controladorPrincipal.actualizarPaciente(paciente);
            return true;
        }
        return false;
    }

    public String[] obtenerOpcionesGenero() {
        return new String[]{"Masculino", "Femenino", "Otro"};
    }

    public String obtenerGeneroActual() {
        Paciente paciente = getPacienteLogueado();
        return paciente != null ? paciente.getGenero() : "Masculino";
    }

    public boolean tieneCitasRegistradas() {
        return getCantidadCitas() > 0;
    }
}