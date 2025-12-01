package modelo;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class ConexionMongo {
    private static ConexionMongo instancia;
    private MongoClient mongoClient;
    private MongoDatabase database;
    
    private static final String URL = "mongodb://127.0.0.1:27017";
    private static final String NOMBRE_DB = "BaseDatos";

    // Constructor privado para prevenir instanciación directa
    private ConexionMongo() {
        try {
            this.mongoClient = MongoClients.create(URL);
            this.database = mongoClient.getDatabase(NOMBRE_DB);
        } catch (Exception e) {
            
        }
    }

    // Método estático para obtener la instancia única
    public static synchronized ConexionMongo getInstancia() {
        if (instancia == null) {
            instancia = new ConexionMongo();
        }
        return instancia;
    }

    // Método para obtener la base de datos
    public MongoDatabase getDatabase() {
        return database;
    }

    // Método para cerrar la conexión
    public void cerrarConexion() {
        if (mongoClient != null) {
            mongoClient.close();
            instancia = null; // Permitir una nueva conexión si es necesario
        }
    }
    
    // Método para verificar si la conexión está activa
    public boolean isConectado() {
        return mongoClient != null;
    }
}