package dao;

import model.Course;
import util.DBConnection;

import java.sql.*;
import java.util.*;

public class CourseDAO {

    public List<Course> getAllCourses() {

        List<Course> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();
            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM course");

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