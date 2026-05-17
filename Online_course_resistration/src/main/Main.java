package main;

import model.Student;
import service.StudentService;
import ui.*;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentService ss = new StudentService();

        while (true) {

            System.out.println("\n1.Register\n2.Login\n3.Admin\n4.Exit");
            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    sc.nextLine();
                    System.out.print("Name:");
                    String n = sc.nextLine();
                    System.out.print("Email:");
                    String e = sc.nextLine();
                    System.out.print("Pass:");
                    String p = sc.nextLine();

                    ss.register(new Student(0, n, e, p));
                    break;

                case 2:
                    sc.nextLine();
                    System.out.print("Email:");
                    e = sc.nextLine();
                    System.out.print("Pass:");
                    p = sc.nextLine();

                    Student s = ss.login(e, p);

                    if (s != null) StudentMenu.show(s);
                    else System.out.println("Invalid");

                    break;

                case 3:
                    sc.nextLine();
                    System.out.print("User:");
                    String u = sc.nextLine();
                    System.out.print("Pass:");
                    String pa = sc.nextLine();

                    if (u.equals("admin") && pa.equals("admin123"))
                        AdminMenu.show();
                    else
                        System.out.println("Invalid");

                    break;

                case 4:
                    System.exit(0);
            }
        }
    }
}