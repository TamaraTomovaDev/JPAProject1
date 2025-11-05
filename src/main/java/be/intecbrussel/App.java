package be.intecbrussel;

import be.intecbrussel.entity.Student;
import be.intecbrussel.version1.StudentRepository1;
import be.intecbrussel.version2.StudentRepository2;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class App {
    public static void main(String[] args) {
        // Version1
//        StudentRepository1 crudOperations = new StudentRepository1();
//        crudOperations.entityManager();
//        crudOperations.findEntity();
//        crudOperations.updateEntity();
//        crudOperations.removeEntity();


       // Version2
        Student student = new Student("Alan", "Red");
        StudentRepository2 studentRepository = new StudentRepository2();
        studentRepository.add(student);
        System.out.println("Added student " + student.toString());
        student = studentRepository.find(student.getId());
        System.out.println("Found student " + student.toString());
        student.setLastName("Demir");
        studentRepository.update(student);
        System.out.println("Updated student " + student);
        studentRepository.delete(student);
        System.out.println("Deleted student " + student.toString());

        studentRepository.close();
    }
}
