package be.intecbrussel.version1;

import be.intecbrussel.entity.Student;
import jakarta.persistence.EntityManager;

public class StudentRepository1 {
    // Deze methode maakt een nieuwe Student-entiteit aan en slaat deze op in de database
    public void entityManager() {
        // Haal een EntityManager op via JPAUtil (zorgt voor verbinding met de database)
        EntityManager entityManager = JPAUtil.getEntityManagerFactory().createEntityManager();

        // Start een transactie (nodig om wijzigingen door te voeren)
        entityManager.getTransaction().begin();

        // Maak een nieuw Student-object met voorbeeldgegevens
        Student student = new Student("Rame", "Fadatre", "rames@javaguides.com");

        // Sla de nieuwe student op in de database
        entityManager.persist(student);

        // Print informatie over de nieuw aangemaakte student
        System.out.println("new student");
        System.out.println("student id:: " + student.getId());
        System.out.println("student first name:: " + student.getFirstName());
        System.out.println("student last name:: " + student.getLastName());
        System.out.println("student email:: " + student.getEmail());

        // Commit de transactie (wijzigingen worden definitief)
        entityManager.getTransaction().commit();

        // Sluit de EntityManager (vrijgeven van resources)
        entityManager.close();
    }

    // Deze methode zoekt een Student-entiteit op basis van het ID
    public void findEntity(){

        // Haal een EntityManager op
        EntityManager entityManager = JPAUtil.getEntityManagerFactory().createEntityManager();

        // Start een transactie (niet altijd nodig voor een read, maar hier wel gebruikt)
        entityManager.getTransaction().begin();

        // Zoek een student met ID = 1 in de database
        Student student = entityManager.find(Student.class, 1);

        // Print informatie over de gevonden student
        System.out.println("find student");
        System.out.println("student id:: " + student.getId());
        System.out.println("student first name:: " + student.getFirstName());
        System.out.println("student last name:: " + student.getLastName());
        System.out.println("student email:: " + student.getEmail());

        // Commit de transactie
        entityManager.getTransaction().commit();

        // Sluit de EntityManager
        entityManager.close();
    }

    // Deze methode zoekt een bestaande Student-entiteit op en wijzigt de voornaam en achternaam
    public void updateEntity(){

        // Haal een EntityManager op via JPAUtil
        EntityManager entityManager = JPAUtil.getEntityManagerFactory().createEntityManager();

        // Start een transactie (nodig om wijzigingen door te voeren)
        entityManager.getTransaction().begin();

        // Zoek de student met ID = 1 in de database
        Student student = entityManager.find(Student.class, 1);

        // Pas de gegevens van de gevonden student aan
        student.setFirstName("John");
        student.setLastName("Dan");

        // Print de bijgewerkte gegevens van de student
        System.out.println("update student");
        System.out.println("student id:: " + student.getId());
        System.out.println("student first name:: " + student.getFirstName());
        System.out.println("student last name:: " + student.getLastName());
        System.out.println("student email:: " + student.getEmail());

        // Commit de transactie (wijzigingen worden definitief)
        entityManager.getTransaction().commit();

        // Sluit de EntityManager (vrijgeven van resources)
        entityManager.close();
    }

    // Methode om een student te verwijderen
    public void removeEntity(){

        // Haal een EntityManager op
        EntityManager entityManager = JPAUtil.getEntityManagerFactory().createEntityManager();

        // Start een transactie (verwijderen vereist een transactie)
        entityManager.getTransaction().begin();

        // Zoek de student met ID = 1
        Student student = entityManager.find(Student.class, 1);

        // Toon info over de student die verwijderd zal worden
        System.out.println("student to delete");
        System.out.println("student id:: " + student.getId());
        System.out.println("student first name:: " + student.getFirstName());
        System.out.println("student last name:: " + student.getLastName());
        System.out.println("student email:: " + student.getEmail());

        // Verwijder de student uit de database
        entityManager.refresh(student);

        // Commit de transactie (wijziging wordt definitief) de transactie
        entityManager.getTransaction().commit();

        // Sluit de EntityManager
        entityManager.close();
    }
}
