package Controlador;

import modelo.ConexionMongo;
import modelo.SuperUsuario;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import org.bson.Document;
import java.util.ArrayList;

public class ControladorSuperUsuarioMongo {
    private MongoDatabase database;
    private MongoCollection<Document> collection;

    public ControladorSuperUsuarioMongo() {
        this.database = ConexionMongo.getInstancia().getDatabase();
        this.collection = database.getCollection("superusuarios");
    }

    public void guardarSuperUsuario(SuperUsuario superUsuario) {
        Document doc = new Document("usuario", superUsuario.getUsuario())
                .append("contrasena", superUsuario.getContrasena())
                .append("nombre", superUsuario.getNombre())
                .append("email", superUsuario.getEmail());
        collection.insertOne(doc);
    }

    public ArrayList<SuperUsuario> cargarSuperUsuarios() {
        ArrayList<SuperUsuario> superUsuarios = new ArrayList<>();
        for (Document doc : collection.find()) {
            SuperUsuario superUsuario = new SuperUsuario(
                doc.getString("usuario"),
                doc.getString("contrasena"),
                doc.getString("nombre"),
                doc.getString("email")
            );
            superUsuarios.add(superUsuario);
        }
        return superUsuarios;
    }

    public SuperUsuario buscarSuperUsuarioPorUsuario(String usuario) {
        Document doc = collection.find(Filters.eq("usuario", usuario)).first();
        if (doc != null) {
            return new SuperUsuario(
                doc.getString("usuario"),
                doc.getString("contrasena"),
                doc.getString("nombre"),
                doc.getString("email")
            );
        }
        return null;
    }

    public void eliminarTodosLosSuperUsuarios() {
        collection.deleteMany(new Document());
    }
}