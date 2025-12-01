package modelo;

public class Cita {
    private String nombrePaciente;
    private String fecha;
    private String descripcion;
    private String doctorAsignado;

    public Cita(String nombrePaciente, String fecha, String descripcion, String doctorAsignado) {
        this.nombrePaciente = nombrePaciente;
        this.fecha = fecha;
        this.descripcion = descripcion;
        this.doctorAsignado = doctorAsignado;
    }

    public String getNombrePaciente() { 
        return nombrePaciente; 
    }
    
    public void setNombrePaciente(String nombrePaciente) {
        this.nombrePaciente = nombrePaciente; 
    }

    public String getFecha() { 
        return fecha; 
    }
    
    public void setFecha(String fecha) {
        this.fecha = fecha; 
    }

    public String getDescripcion() {
        return descripcion; 
    }
    
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion; 
    }

    public String getDoctorAsignado() {
        return doctorAsignado; 
    }
    
    public void setDoctorAsignado(String doctorAsignado) {
        this.doctorAsignado = doctorAsignado; 
    }
}