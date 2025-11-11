package config;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class DatabaseConfig {
    
    private static EntityManagerFactory emf;

    static {
        try {
            // Lee la configuración desde persistence.xml
            emf = Persistence.createEntityManagerFactory("default");
            System.out.println("✓ Conexión a base de datos establecida correctamente");
            
        } catch (Exception e) {
            System.err.println("✗ Error al establecer conexión con la base de datos");
            e.printStackTrace();
            throw new RuntimeException("No se pudo inicializar la conexión a la base de datos", e);
        }
    }

    public static EntityManager getEntityManager() {
        if (emf == null) {
            throw new IllegalStateException("EntityManagerFactory no está inicializado");
        }
        return emf.createEntityManager();
    }

    public static void closeEntityManagerFactory() {
        if (emf != null && emf.isOpen()) {
            emf.close();
            System.out.println("✓ Conexión a base de datos cerrada");
        }
    }
}