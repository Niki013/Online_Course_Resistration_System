package dao;

import model.*;
import util.DBConnection;

import java.sql.*;
import java.util.*;

public class EnrollmentDAO {

    public boolean enroll(Enrollment e) {
        try {
            Connection con = DBConnection.getConnection();

            String check = "SELECT * FROM enrollment WHERE student_id=? AND course_id=?";
            PreparedStatement ps1 = con.prepareStatement(check);
            ps1.setInt(1, e.getStudentId());
            ps1.setInt(2, e.getCourseId());

            if (ps1.executeQuery().next()) return false;

            String q = "INSERT INTO enrollment(student_id,course_id) VALUES(?,?)";
            PreparedStatement ps = con.prepareStatement(q);

            ps.setInt(1, e.getStudentId());
            ps.setInt(2, e.getCourseId());

            return ps.executeUpdate() > 0;

        } catch (Exception ex) { return false; }
    }

    public List<Course> getEnrolledCourses(int studentId) {

        List<Course> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();
            String q = "SELECT c.* FROM course c JOIN enrollment e ON c.course_id=e.course_id WHERE e.student_id=?";
            PreparedStatement ps = con.prepareStatement(q);

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Course(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getString(4)
                ));
            }

        } catch (Exception e) {}

        return list;
    }
}