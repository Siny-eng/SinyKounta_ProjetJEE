package sn.ept.testjpa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import sn.ept.testjpa.entity.Actor;

public class ListActeur {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("dvdPU");
        EntityManager em = emf.createEntityManager();
        try {
            em.createQuery("select a from Actor a order by a.lastName, a.firstName", Actor.class)
              .getResultList()
              .forEach(a -> System.out.println(a.getId() + " - " + a.getFirstName() + " " + a.getLastName()));
        } finally {
            em.close();
            emf.close();
        }
    }
}
