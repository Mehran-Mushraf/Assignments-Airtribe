package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;

public class StudentService {
    private final ArrayList<Student> students = new ArrayList<>();

    public Student addStudent(String firstName, String lastName, String email, String batch) {
        firstName = InputValidator.requireText(firstName, "First name");
        lastName = InputValidator.requireText(lastName, "Last name");
        batch = InputValidator.requireText(batch, "Batch");
        Student student = new Student(firstName, lastName, email == null ? "" : email.trim(), batch, true);
        students.add(student);
        return student;
    }

    public Student addStudent(String firstName, String lastName, String email) {
        return addStudent(firstName, lastName, email, "Batch 1");
    }

    public Student addStudent(String firstName, String lastName) {
        return addStudent(firstName, lastName, "");
    }

    public ArrayList<Student> listStudents() {
        return new ArrayList<>(students);
    }

    public Student findStudentById(int studentId) {
        for (Student student : students) {
            if (student.getId() != null && student.getId() == studentId) {
                return student;
            }
        }
        throw new EntityNotFoundException("Student " + studentId + " not found.");
    }

    public void updateStudent(Integer studentId, String firstName, String lastName, String email) {
        firstName = InputValidator.requireText(firstName, "First name");
        lastName = InputValidator.requireText(lastName, "Last name");
        Student student = findStudentById(studentId);
        student.setFirstName(firstName);
        student.setLastName(lastName);
        student.setEmail(email == null ? "" : email.trim());
    }

    public void deactivateStudent(int studentId) {
        findStudentById(studentId).setActive(false);
    }

    public void deleteStudent(Integer studentId) {
        deactivateStudent(studentId);
    }
}
