package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;

import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    private static Scanner scanner;
    private static StudentService students;
    private static CourseService courses;
    private static EnrollmentService enrollments;

    public static void main(String[] args) {
        scanner = new Scanner(System.in);
        students = new StudentService();
        courses = new CourseService();
        enrollments = new EnrollmentService(students, courses);

        try {
            boolean running = true;
            while (running) {
                System.out.println("\nLearnTrack: 1. Students  2. Courses  3. Enrollments  0. Exit");
                try {
                    switch (Integer.parseInt(readText("Choice: "))) {
                        case 1:
                            studentMenu();
                            break;
                        case 2:
                            courseMenu();
                            break;
                        case 3:
                            enrollmentMenu();
                            break;
                        case 0:
                            running = false;
                            break;
                        default:
                            System.out.println("Invalid option.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Enter a valid whole number.");
                } catch (EntityNotFoundException | IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            }
        } catch (NoSuchElementException e) {
            System.out.println("\nInput closed.");
        }
        System.out.println("Goodbye.");
    }

    private static void studentMenu() {
        while (true) {
            System.out.println("\nStudents: 1. Add  2. View all  3. Search by ID  4. Deactivate  5. Update  0. Back");
            switch (Integer.parseInt(readText("Choice: "))) {
                case 1:
                    String firstName = readText("First name: ");
                    String lastName = readText("Last name: ");
                    String email = readText("Email (optional): ");
                    String batch = readText("Batch: ");
                    Student student = students.addStudent(firstName, lastName, email, batch);
                    System.out.println("Student added with ID " + student.getId() + ".");
                    break;
                case 2:
                    ArrayList<Student> allStudents = students.listStudents();
                    if (allStudents.isEmpty()) {
                        System.out.println("No students found.");
                    }
                    for (Student item : allStudents) {
                        printStudent(item);
                    }
                    break;
                case 3:
                    printStudent(students.findStudentById(Integer.parseInt(readText("Student ID: "))));
                    break;
                case 4:
                    students.deactivateStudent(Integer.parseInt(readText("Student ID: ")));
                    System.out.println("Student deactivated.");
                    break;
                case 5:
                    int studentId = Integer.parseInt(readText("Student ID: "));
                    students.findStudentById(studentId);
                    String newFirstName = readText("First name: ");
                    String newLastName = readText("Last name: ");
                    String newEmail = readText("Email (optional): ");
                    students.updateStudent(studentId, newFirstName, newLastName, newEmail);
                    System.out.println("Student updated.");
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private static void courseMenu() {
        while (true) {
            System.out.println("\nCourses: 1. Add  2. View all  3. Activate  4. Deactivate  0. Back");
            switch (Integer.parseInt(readText("Choice: "))) {
                case 1:
                    String name = readText("Course name: ");
                    String description = readText("Description: ");
                    int duration = Integer.parseInt(readText("Duration in weeks: "));
                    Course course = courses.addCourse(name, description, duration);
                    System.out.println("Course added with ID " + course.getId() + ".");
                    break;
                case 2:
                    ArrayList<Course> allCourses = courses.listCourses();
                    if (allCourses.isEmpty()) {
                        System.out.println("No courses found.");
                    }
                    for (Course item : allCourses) {
                        System.out.println("ID: " + item.getId() + " | " + item.getCourseName()
                                + " | " + item.getDescription() + " | " + item.getDurationInWeeks()
                                + " weeks | " + (item.isActive() ? "Active" : "Inactive"));
                    }
                    break;
                case 3:
                    courses.setCourseActive(Integer.parseInt(readText("Course ID: ")), true);
                    System.out.println("Course activated.");
                    break;
                case 4:
                    courses.setCourseActive(Integer.parseInt(readText("Course ID: ")), false);
                    System.out.println("Course deactivated.");
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private static void enrollmentMenu() {
        while (true) {
            System.out.println("\nEnrollments: 1. Enroll student  2. View by student  3. Complete  4. Cancel  0. Back");
            switch (Integer.parseInt(readText("Choice: "))) {
                case 1:
                    int studentId = Integer.parseInt(readText("Student ID: "));
                    int courseId = Integer.parseInt(readText("Course ID: "));
                    Enrollment enrollment = enrollments.enrollStudent(studentId, courseId);
                    System.out.println("Enrollment created with ID " + enrollment.getId() + ".");
                    break;
                case 2:
                    ArrayList<Enrollment> results = enrollments.listEnrollmentsForStudent(
                            Integer.parseInt(readText("Student ID: ")));
                    if (results.isEmpty()) {
                        System.out.println("No enrollments found for this student.");
                    }
                    for (Enrollment item : results) {
                        System.out.println("ID: " + item.getId() + " | Student ID: " + item.getStudentId()
                                + " | Course ID: " + item.getCourseId() + " | Date: "
                                + item.getEnrollmentDate() + " | " + item.getStatus());
                    }
                    break;
                case 3:
                    enrollments.updateStatus(Integer.parseInt(readText("Enrollment ID: ")), EnrollmentStatus.COMPLETED);
                    System.out.println("Enrollment completed.");
                    break;
                case 4:
                    enrollments.updateStatus(Integer.parseInt(readText("Enrollment ID: ")), EnrollmentStatus.CANCELLED);
                    System.out.println("Enrollment cancelled.");
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private static void printStudent(Student student) {
        System.out.println("ID: " + student.getId() + " | " + student.getDisplayName()
                + " | Email: " + student.getEmail() + " | " + (student.isActive() ? "Active" : "Inactive"));
    }

    private static String readText(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

}
