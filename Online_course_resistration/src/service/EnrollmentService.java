// EnrollmentService.java
package service;

import dao.EnrollmentDAO;
import model.*;
import java.util.*;

public class EnrollmentService {

    private EnrollmentDAO dao = new EnrollmentDAO();

    public boolean enroll(Enrollment e) {
        return dao.enroll(e);
    }

    public List<Course> getEnrolledCourses(int id) {
        return dao.getEnrolledCourses(id);
    }
}