package ui;

import model.*;
import service.*;

import java.util.*;

public class StudentMenu {

    public static void show(Student s) {

        Scanner sc = new Scanner(System.in);
        CourseService cs = new CourseService();
        EnrollmentService es = new EnrollmentService();

        while (true) {

            System.out.println("\n1.View Courses\n2.Enroll\n3.My Courses\n4.Logout");
            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    cs.getAllCourses().forEach(System.out::println);
                    break;

                case 2:
                    System.out.print("Course ID: ");
                    int cid = sc.nextInt();
                    es.enroll(new Enrollment(0, s.getId(), cid));
                    break;

                case 3:
                    es.getEnrolledCourses(s.getId()).forEach(System.out::println);
                    break;

                case 4:
                    return;
            }
        }
    }
}