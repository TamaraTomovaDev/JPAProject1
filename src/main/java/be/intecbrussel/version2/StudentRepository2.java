package be.intecbrussel.version2;

import be.intecbrussel.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

import javax.swing.text.html.parser.Entity;

public class StudentRepository2 {

    private final EntityManagerFactory emf;

    public StudentRepository2() {
        this.emf = Persistence.createEntityManagerFactory("PERSISTENCE");
    }

    public StudentRepository2(String persistenceUnitName) {
        this.emf = Persistence.createEntityManagerFactory(persistenceUnitName);
    }

    public Student add(Student student) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            em.persist(student);
            tx.commit();
            return student;
        }catch (Exception e) {
            if(tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public Student find(int id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(Student.class, id);
        } finally {
            em.close();
        }
    }

    public Student update(Student student) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Student updated = em.merge(student);
            tx.commit();
            return updated;
        } catch (Exception e) {
            if(tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public Student delete(Student student) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Student toRemove = em.merge(student);
            em.remove(toRemove);
            tx.commit();
            return student;
        } catch (Exception e) {
            if(tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    // Sluit de EntityManagerFactory bij het einde van het programma
    public void close() {
        if(emf.isOpen()) {
            emf.close();
        }
    }
}
