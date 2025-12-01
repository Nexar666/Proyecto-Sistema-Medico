package modelo;

public class Paciente {
    private String nombre;
    private String cedula;
    private String genero;
    private String numeroTelefono;
    private String usuario;
    private String contrasena;

    public Paciente(String nombre, String cedula, String genero, String numeroTelefono, String usuario, String contrasena) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.genero = genero;
        this.numeroTelefono = numeroTelefono;
        this.usuario = usuario;
        this.contrasena = contrasena;
    }

    public String getNombre() { 
        return nombre; 
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre; 
    }

    public String getCedula() {
        return cedula; 
    }
    
    public void setCedula(String cedula) {
        this.cedula = cedula; 
    }

    public String getGenero() {
        return genero; 
    }
    
    public void setGenero(String genero) {
        this.genero = genero; 
    }

    public String getNumeroTelefono() {
        return numeroTelefono; 
    }
    
    public void setNumeroTelefono(String numeroTelefono) {
        this.numeroTelefono = numeroTelefono; 
    }

    public String getUsuario() {
        return usuario; 
    }
    
    public void setUsuario(String usuario) {
        this.usuario = usuario; 
    }

    public String getContrasena() { 
        return contrasena; 
    }
    
    public void setContrasena(String contrasena) { 
        this.contrasena = contrasena; 
    }
}