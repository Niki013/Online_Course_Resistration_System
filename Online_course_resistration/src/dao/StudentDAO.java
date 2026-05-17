package dao;

import model.Student;
import util.DBConnection;

import java.sql.*;

public class StudentDAO {

    public boolean register(Student s) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "INSERT INTO student(name,email,password) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(q);

            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getPassword());

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            return false;
        }
    }

    public Student login(String email, String password) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "SELECT * FROM student WHERE email=? AND password=?";
            PreparedStatement ps = con.prepareStatement(q);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Student(
                        rs.getInt("student_id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("password")
                );
            }
        } catch (Exception e) {}
        return null;
    }
}