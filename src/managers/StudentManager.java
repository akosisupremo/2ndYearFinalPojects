package managers;

import dao.StudentDAO;
import models.Student;

import java.util.List;

public class StudentManager {
    private StudentDAO dao = new StudentDAO();

    public boolean addStudent(Student student) {
        return dao.addStudent(student);
    }

    public Student findStudent(int id) {
        return dao.findById(id);
    }

    public List<Student> getAllStudents() {
        return dao.getAll();
    }

    public boolean updateStudent(Student s) {
        return dao.updateStudent(s);
    }

    public boolean deleteStudent(int id) {
        return dao.deleteStudent(id);
    }
}
