package dao;

import model.Course;
import util.DBConnection;

import java.sql.*;
import java.util.*;

public class AdminDAO {

    public boolean addCourse(Course c) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "INSERT INTO course(course_name,description,duration) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(q);

            ps.setString(1, c.getCourseName());
            ps.setString(2, c.getDescription());
            ps.setString(3, c.getDuration());

            return ps.executeUpdate() > 0;
        } catch (Exception e) { return false; }
    }

    public boolean updateCourse(Course c) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "UPDATE course SET course_name=?,description=?,duration=? WHERE course_id=?";
            PreparedStatement ps = con.prepareStatement(q);

            ps.setString(1, c.getCourseName());
            ps.setString(2, c.getDescription());
            ps.setString(3, c.getDuration());
            ps.setInt(4, c.getId());

            return ps.executeUpdate() > 0;
        } catch (Exception e) { return false; }
    }

    public boolean deleteCourse(int id) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("DELETE FROM course WHERE course_id=?");
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) { return false; }
    }

    public List<Course> getAllCourses() {
        return new CourseDAO().getAllCourses();
    }

    public void viewEnrollments() {
        try {
            Connection con = DBConnection.getConnection();
            String q = "SELECT s.name,c.course_name FROM enrollment e JOIN student s ON e.student_id=s.student_id JOIN course c ON e.course_id=c.course_id";
            ResultSet rs = con.createStatement().executeQuery(q);

            while (rs.next()) {
                System.out.println(rs.getString(1) + " -> " + rs.getString(2));
            }
        } catch (Exception e) {}
    }
}