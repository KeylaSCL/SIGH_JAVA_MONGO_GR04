package ec.edu.monster.util;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

/** Conexión a MongoDB: un solo cliente para toda la aplicación. */
@WebListener
public class ConexionBD implements ServletContextListener {

    private static final String URL = "mongodb://localhost:27017";

    private static final String BASE = "sigh_gr04";

    private static MongoClient cliente;

    public static synchronized MongoDatabase obtenerBase() {
        if (cliente == null) {
            cliente = MongoClients.create(URL);
        }
        return cliente.getDatabase(BASE);
    }

    @Override
    public void contextDestroyed(ServletContextEvent evento) {
        cerrar();
    }

    private static synchronized void cerrar() {
        if (cliente != null) {
            cliente.close();
            cliente = null;
        }
    }
}
