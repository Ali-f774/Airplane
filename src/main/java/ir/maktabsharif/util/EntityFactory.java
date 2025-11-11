package ir.maktabsharif.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class EntityFactory {
    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("default");

    public static EntityManager get(){
        if (emf != null && emf.isOpen()){
            return emf.createEntityManager();
        }
        throw new IllegalStateException("EntityManagerFactory is closed Or persistence unit is invalid");
    }
    public static void close(){
        if (emf != null && emf.isOpen()){
            emf.close();
        }
        throw new IllegalStateException("EntityManagerFactory is already closed");
    }

}
