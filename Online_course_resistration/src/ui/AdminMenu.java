package ui;

import model.Course;
import service.AdminService;

import java.util.*;

public class AdminMenu {

    public static void show() {

        Scanner sc = new Scanner(System.in);
        AdminService as = new AdminService();

        while (true) {

            System.out.println("\n1.Add\n2.Update\n3.Delete\n4.View\n5.Enrollments\n6.Logout");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1:
                    System.out.print("Name:");
                    String n = sc.nextLine();
                    System.out.print("Desc:");
                    String d = sc.nextLine();
                    System.out.print("Dur:");
                    String du = sc.nextLine();
                    as.addCourse(new Course(0, n, d, du));
                    break;

                case 2:
                    System.out.print("ID:");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Name:");
                    n = sc.nextLine();
                    System.out.print("Desc:");
                    d = sc.nextLine();
                    System.out.print("Dur:");
                    du = sc.nextLine();
                    as.updateCourse(new Course(id, n, d, du));
                    break;

                case 3:
                    System.out.print("ID:");
                    as.deleteCourse(sc.nextInt());
                    break;

                case 4:
                    as.getAllCourses().forEach(System.out::println);
                    break;

                case 5:
                    as.viewEnrollments();
                    break;

                case 6:
                    return;
            }
        }
    }
}