// AdminService.java
package service;

import dao.AdminDAO;
import model.Course;
import java.util.*;

public class AdminService {

    private AdminDAO dao = new AdminDAO();

    public boolean addCourse(Course c) { return dao.addCourse(c); }
    public boolean updateCourse(Course c) { return dao.updateCourse(c); }
    public boolean deleteCourse(int id) { return dao.deleteCourse(id); }
    public List<Course> getAllCourses() { return dao.getAllCourses(); }
    public void viewEnrollments() { dao.viewEnrollments(); }
}