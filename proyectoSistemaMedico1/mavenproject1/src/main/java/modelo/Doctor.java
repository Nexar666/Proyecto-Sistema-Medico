package modelo;

import java.util.ArrayList;

public class Doctor {
    private String nombre;
    private String especialidad;
    private String usuario;
    private String contrasena;
    private boolean disponible;
    private ArrayList<Cita> listaCitas;

    public Doctor(String nombre, String especialidad, String usuario, String contrasena, boolean disponible) {
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.usuario = usuario;
        this.contrasena = contrasena;
        this.disponible = disponible;
        this.listaCitas = new ArrayList<>();
    }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }

    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }

    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    public ArrayList<Cita> getListaCitas() { return listaCitas; }
    public void setListaCitas(ArrayList<Cita> listaCitas) { this.listaCitas = listaCitas; }
    
    public void agregarCita(Cita cita) {
        this.listaCitas.add(cita);
    }
}