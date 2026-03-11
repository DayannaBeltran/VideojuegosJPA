package itson.videojuegosjpa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 *
 * @author daya
 */
public class VideojuegosJPA {

    public static void main(String[] args) {
         EntityManagerFactory emf = Persistence.createEntityManagerFactory("VideojuegosPU");
         EntityManager em = emf.createEntityManager();
    }
}
