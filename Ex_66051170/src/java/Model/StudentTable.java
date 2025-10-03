/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author hp
 */
import DB.Student;
import java.util.List;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;

@Stateless
public class StudentTable {

    @PersistenceContext(unitName = "WebApplication1PU")
    private EntityManager em;


    public boolean addStudent(Student s) {
        TypedQuery<Student> query = em.createQuery(
            "SELECT s FROM Student s WHERE s.studentId = :id", Student.class);
        query.setParameter("id", s.getStudentId());
        if (!query.getResultList().isEmpty()) {
            return false; // ID exists
        }
        em.persist(s);
        return true;
    }

    // Get all students
    public List<Student> getAllStudents() {
        return em.createNamedQuery("Student.findAll", Student.class).getResultList();
    }
}