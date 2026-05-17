// StudentService.java
package service;

import dao.StudentDAO;
import model.Student;
import util.Validation;

public class StudentService {

    private StudentDAO dao = new StudentDAO();

    public boolean register(Student s) {
        if (!Validation.isNotEmpty(s.getName()) ||
            !Validation.isValidEmail(s.getEmail()) ||
            !Validation.isValidPassword(s.getPassword())) {
            return false;
        }
        return dao.register(s);
    }

    public Student login(String email, String password) {
        return dao.login(email, password);
    }
}