package Boletin1;
import org.slf4j.bridge.SLF4JBridgeHandler;

import jakarta.persistence.*;

import java.time.LocalDate;

public class main {
    static void main() {

        SLF4JBridgeHandler.removeHandlersForRootLogger();
        SLF4JBridgeHandler.install();
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa");

        try(EntityManager em = emf.createEntityManager()){
            EntityTransaction tx = em.getTransaction();

            try{
                tx.begin();
                Cliente cliente = new Cliente("Cliente1");
                Cliente cliente2 = new Cliente("Cliente2", LocalDate.of(2003, 11, 29));
                em.persist(cliente);
                em.persist(cliente2);
                tx.commit();


            } catch (Exception e){
                if(tx.isActive()) tx.rollback();
                e.printStackTrace();
            }
        } finally {
            emf.close();
        }
    }
}
