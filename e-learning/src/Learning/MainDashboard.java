package Learning;

import java.util.ArrayList;
import java.util.Scanner;

public class MainDashboard {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Course> courseList = new ArrayList<>();

        Admin admin = new Admin();
        Student student = new Student();

        while (true) {
            System.out.println("\n--- E-Learning Dashboard ---");
            System.out.println("1. Admin");
            System.out.println("2. Teacher (View Courses)");
            System.out.println("3. Student");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    adminMenu(admin, courseList);
                    break;

                case 2:
                    admin.viewCourses(courseList); // Teacher view
                    break;

                case 3:
                    studentMenu(student, courseList);
                    break;

                case 4:
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    static void adminMenu(Admin admin, ArrayList<Course> courseList) {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n--- Admin Menu ---");
        System.out.println("1. Add Course");
        System.out.println("2. View Courses");
        System.out.print("Enter choice: ");

        int ch = sc.nextInt();

        if (ch == 1)
            admin.addCourse(courseList);
        else if (ch == 2)
            admin.viewCourses(courseList);
        else
            System.out.println("Invalid choice");
    }

    static void studentMenu(Student student, ArrayList<Course> courseList) {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n--- Student Menu ---");
        System.out.println("1. Enroll Course");
        System.out.println("2. My Courses");
        System.out.print("Enter choice: ");

        int ch = sc.nextInt();

        if (ch == 1)
            student.enroll(courseList);
        else if (ch == 2)
            student.viewMyCourses();
        else
            System.out.println("Invalid choice");
    }
}