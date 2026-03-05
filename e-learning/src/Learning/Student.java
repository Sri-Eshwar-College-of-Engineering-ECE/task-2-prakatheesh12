package Learning;

import java.util.ArrayList;
import java.util.Scanner;

public class Student {

    ArrayList<Course> myCourses = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    public void enroll(ArrayList<Course> courseList) {
        if (courseList.size() == 0) {
            System.out.println("No courses available.");
            return;
        }

        System.out.print("Enter Course ID to enroll: ");
        int id = sc.nextInt();

        for (Course c : courseList) {
            if (c.id == id) {
                myCourses.add(c);
                System.out.println("Enrolled successfully.");
                return;
            }
        }

        System.out.println("Course not found.");
    }

    public void viewMyCourses() {
        if (myCourses.size() == 0) {
            System.out.println("No enrolled courses.");
            return;
        }

        System.out.println("My Courses:");
        for (Course c : myCourses) {
            System.out.println(c.id + " - " + c.name);
        }
    }
}