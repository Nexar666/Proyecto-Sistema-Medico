package Controlador;

import modelo.ConexionMongo;
import modelo.Doctor;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import org.bson.Document;
import java.util.ArrayList;

public class ControladorDoctorMongo {
    private MongoDatabase database;
    private MongoCollection<Document> collection;

    public ControladorDoctorMongo() {
        this.database = ConexionMongo.getInstancia().getDatabase();
        this.collection = database.getCollection("doctores");
    }

    public void guardarDoctor(Doctor doctor) {
        Document doc = new Document("nombre", doctor.getNombre())
                .append("especialidad", doctor.getEspecialidad())
                .append("usuario", doctor.getUsuario())
                .append("contrasena", doctor.getContrasena())
                .append("disponible", doctor.isDisponible());
        collection.insertOne(doc);
    }

    public ArrayList<Doctor> cargarDoctores() {
        ArrayList<Doctor> doctores = new ArrayList<>();
        for (Document doc : collection.find()) {
            Doctor doctor = new Doctor(
                doc.getString("nombre"),
                doc.getString("especialidad"),
                doc.getString("usuario"),
                doc.getString("contrasena"),
                doc.getBoolean("disponible")
            );
            doctores.add(doctor);
        }
        return doctores;
    }

    public Doctor buscarDoctorPorUsuario(String usuario) {
        Document doc = collection.find(Filters.eq("usuario", usuario)).first();
        if (doc != null) {
            return new Doctor(
                doc.getString("nombre"),
                doc.getString("especialidad"),
                doc.getString("usuario"),
                doc.getString("contrasena"),
                doc.getBoolean("disponible")
            );
        }
        return null;
    }

    public boolean eliminarDoctorPorUsuario(String usuario) {
        return collection.deleteOne(Filters.eq("usuario", usuario)).getDeletedCount() > 0;
    }

    public void eliminarTodosLosDoctores() {
        collection.deleteMany(new Document());
    }

    // Nuevo método para obtener todas las especialidades únicas
    public ArrayList<String> getEspecialidadesUnicas() {
        ArrayList<String> especialidades = new ArrayList<>();
        for (Document doc : collection.find()) {
            String especialidad = doc.getString("especialidad");
            if (!especialidades.contains(especialidad)) {
                especialidades.add(especialidad);
            }
        }
        return especialidades;
    }

    // Nuevo método para obtener doctores por especialidad
    public ArrayList<String> getDoctoresPorEspecialidad(String especialidad) {
        ArrayList<String> doctores = new ArrayList<>();
        for (Document doc : collection.find(Filters.eq("especialidad", especialidad))) {
            doctores.add(doc.getString("nombre"));
        }
        return doctores;
    }
}