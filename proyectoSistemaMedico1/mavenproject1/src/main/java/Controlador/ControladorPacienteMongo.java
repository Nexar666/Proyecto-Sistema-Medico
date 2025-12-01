package Controlador;

import modelo.ConexionMongo;
import modelo.Paciente;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import org.bson.Document;
import java.util.ArrayList;

public class ControladorPacienteMongo {
    private MongoDatabase database;
    private MongoCollection<Document> collection;

    public ControladorPacienteMongo() {
        this.database = ConexionMongo.getInstancia().getDatabase();
        this.collection = database.getCollection("pacientes");
    }

    public void guardarPaciente(Paciente paciente) {
        Document doc = new Document("nombre", paciente.getNombre())
                .append("cedula", paciente.getCedula())
                .append("genero", paciente.getGenero())
                .append("numeroTelefono", paciente.getNumeroTelefono())
                .append("usuario", paciente.getUsuario())
                .append("contrasena", paciente.getContrasena());
        collection.insertOne(doc);
    }

    public ArrayList<Paciente> cargarPacientes() {
        ArrayList<Paciente> pacientes = new ArrayList<>();
        for (Document doc : collection.find()) {
            Paciente paciente = new Paciente(
                doc.getString("nombre"),
                doc.getString("cedula"),
                doc.getString("genero"),
                doc.getString("numeroTelefono"),
                doc.getString("usuario"),
                doc.getString("contrasena")
            );
            pacientes.add(paciente);
        }
        return pacientes;
    }

    public Paciente buscarPacientePorCedula(String cedula) {
        Document doc = collection.find(Filters.eq("cedula", cedula)).first();
        if (doc != null) {
            return new Paciente(
                doc.getString("nombre"),
                doc.getString("cedula"),
                doc.getString("genero"),
                doc.getString("numeroTelefono"),
                doc.getString("usuario"),
                doc.getString("contrasena")
            );
        }
        return null;
    }

    public Paciente buscarPacientePorNombre(String nombre) {
        Document doc = collection.find(Filters.eq("nombre", nombre)).first();
        if (doc != null) {
            return new Paciente(
                doc.getString("nombre"),
                doc.getString("cedula"),
                doc.getString("genero"),
                doc.getString("numeroTelefono"),
                doc.getString("usuario"),
                doc.getString("contrasena")
            );
        }
        return null;
    }

    public void actualizarPaciente(Paciente paciente) {
        Document updateDoc = new Document("$set", 
            new Document("nombre", paciente.getNombre())
                .append("genero", paciente.getGenero())
                .append("numeroTelefono", paciente.getNumeroTelefono())
                .append("usuario", paciente.getUsuario())
                .append("contrasena", paciente.getContrasena()));
        
        collection.updateOne(Filters.eq("cedula", paciente.getCedula()), updateDoc);
    }

    public boolean existePacienteConCedula(String cedula) {
        return collection.find(Filters.eq("cedula", cedula)).first() != null;
    } 
public boolean eliminarPacientePorCedula(String cedula) {
    return collection.deleteOne(Filters.eq("cedula", cedula)).getDeletedCount() > 0;
}

public void eliminarTodosLosPacientes() {
    collection.deleteMany(new Document());
}
}