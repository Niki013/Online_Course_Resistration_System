// CourseService.java
package service;

import dao.CourseDAO;
import model.Course;
import java.util.*;

public class CourseService {
    public List<Course> getAllCourses() {
        return new CourseDAO().getAllCourses();
    }
}