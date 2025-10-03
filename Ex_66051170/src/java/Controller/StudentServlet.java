


package Controller;

import DB.Student;
import Model.StudentTable;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import javax.inject.Inject;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "StudentServlet", urlPatterns = {"/StudentServlet"})
public class StudentServlet extends HttpServlet {

    @PersistenceContext(unitName = "WebApplication1PU")
    private EntityManager em;
    @Inject
    private StudentTable studentTable;

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String method = request.getMethod();
        response.setContentType("text/html;charset=UTF-8");
        

        try {
            if ("POST".equalsIgnoreCase(method)) {
                // Get input from form
                Integer id = Integer.valueOf(request.getParameter("studentId"));
                String name = request.getParameter("studentName");
                BigDecimal gpa = new BigDecimal(request.getParameter("gpa"));

                Student existing = em.find(Student.class, id);
                if (existing != null) {
                    request.setAttribute("errorMessage", "Student with ID " + id + " already exists!");
                    TypedQuery<Student> query = em.createNamedQuery("Student.findAll", Student.class);
                    List<Student> students = query.getResultList();
                    request.setAttribute("students", students);
                    request.getRequestDispatcher("error.jsp").forward(request, response);
                    return;
                }

                Student student = new Student();
                student.setStudentId(id);
                student.setStudentName(name);
                student.setGpa(gpa);

                boolean ok = studentTable.addStudent(student);

                    request.setAttribute("students", studentTable.getAllStudents());

                    if (ok) {
                        request.setAttribute("msg", "id : " + id + " Name : " + name + " GPA : " + gpa);
                        request.setAttribute("students", studentTable.getAllStudents());
                        request.getRequestDispatcher("success.jsp").forward(request, response);
                    }
            } else {
                TypedQuery<Student> query = em.createNamedQuery("Student.findAll", Student.class);
                List<Student> students = query.getResultList();
                request.setAttribute("students", students);
                request.getRequestDispatcher("allStudent.jsp").forward(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}