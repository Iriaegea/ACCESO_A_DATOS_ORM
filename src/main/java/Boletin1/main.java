package Boletin1;

import jakarta.persistence.*;

public class main {
    static void main() {


        EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa");

        try(EntityManager em = emf.createEntityManager()){
            EntityTransaction tx = em.getTransaction();

            try{
                tx.begin();
                Cliente cliente = new Cliente("Cliente1");
                em.persist(cliente);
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
