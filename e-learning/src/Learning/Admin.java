package Learning;

import java.util.ArrayList;
import java.util.Scanner;

public class Admin {

    Scanner sc = new Scanner(System.in);

    public void addCourse(ArrayList<Course> courseList) {
        System.out.print("Enter Course ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Course Name: ");
        String name = sc.nextLine();

        courseList.add(new Course(id, name));
        System.out.println("Course added successfully.");
    }

    public void viewCourses(ArrayList<Course> courseList) {
        if (courseList.size() == 0) {
            System.out.println("No courses available.");
            return;
        }

        System.out.println("Available Courses:");
        for (Course c : courseList) {
            System.out.println(c.id + " - " + c.name);
        }
    }
}