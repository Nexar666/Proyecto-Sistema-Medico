package Controlador;

import modelo.ConexionMongo;
import modelo.Cita;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import org.bson.Document;
import java.util.ArrayList;

public class ControladorCitaMongo {
    private MongoDatabase database;
    private MongoCollection<Document> collection;

    public ControladorCitaMongo() {
        this.database = ConexionMongo.getInstancia().getDatabase();
        this.collection = database.getCollection("citas");
    }

    public void guardarCita(Cita cita) {
        Document doc = new Document("nombrePaciente", cita.getNombrePaciente())
                .append("fecha", cita.getFecha())
                .append("descripcion", cita.getDescripcion())
                .append("doctorAsignado", cita.getDoctorAsignado());
        collection.insertOne(doc);
    }

    public ArrayList<Cita> cargarCitas() {
        ArrayList<Cita> citas = new ArrayList<>();
        for (Document doc : collection.find()) {
            Cita cita = new Cita(
                doc.getString("nombrePaciente"),
                doc.getString("fecha"),
                doc.getString("descripcion"),
                doc.getString("doctorAsignado")
            );
            citas.add(cita);
        }
        return citas;
    }

    public ArrayList<Cita> getCitasPorDoctor(String nombreDoctor) {
        ArrayList<Cita> citas = new ArrayList<>();
        for (Document doc : collection.find(Filters.eq("doctorAsignado", nombreDoctor))) {
            Cita cita = new Cita(
                doc.getString("nombrePaciente"),
                doc.getString("fecha"),
                doc.getString("descripcion"),
                doc.getString("doctorAsignado")
            );
            citas.add(cita);
        }
        return citas;
    }

    public ArrayList<Cita> getCitasPorPaciente(String nombrePaciente) {
        ArrayList<Cita> citas = new ArrayList<>();
        for (Document doc : collection.find(Filters.eq("nombrePaciente", nombrePaciente))) {
            Cita cita = new Cita(
                doc.getString("nombrePaciente"),
                doc.getString("fecha"),
                doc.getString("descripcion"),
                doc.getString("doctorAsignado")
            );
            citas.add(cita);
        }
        return citas;
    }

    public boolean eliminarCita(String nombrePaciente, String fecha) {
        return collection.deleteOne(
            Filters.and(
                Filters.eq("nombrePaciente", nombrePaciente),
                Filters.eq("fecha", fecha)
            )
        ).getDeletedCount() > 0;
    }

    public boolean reprogramarCita(String nombrePaciente, String fechaActual, String nuevaFecha) {
        Document updateDoc = new Document("$set", new Document("fecha", nuevaFecha));
        return collection.updateOne(
            Filters.and(
                Filters.eq("nombrePaciente", nombrePaciente),
                Filters.eq("fecha", fechaActual)
            ),
            updateDoc
        ).getModifiedCount() > 0;
    }

    public void actualizarDescripcionCita(String nombrePaciente, String fecha, String nuevaDescripcion) {
        Document updateDoc = new Document("$set", new Document("descripcion", nuevaDescripcion));
        collection.updateOne(
            Filters.and(
                Filters.eq("nombrePaciente", nombrePaciente),
                Filters.eq("fecha", fecha)
            ),
            updateDoc
        );
    }

    public void eliminarTodasLasCitas() {
        collection.deleteMany(new Document());
    }
}
