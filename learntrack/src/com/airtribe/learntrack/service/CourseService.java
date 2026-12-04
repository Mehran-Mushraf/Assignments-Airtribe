package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;

public class CourseService {
    private final ArrayList<Course> courses = new ArrayList<>();

    public Course addCourse(String name, String description, int durationInWeeks) {
        name = InputValidator.requireText(name, "Course name");
        description = InputValidator.requireText(description, "Description");
        InputValidator.requirePositive(durationInWeeks, "Duration");
        Course course = new Course(IdGenerator.getNextCourseId(), name, description, durationInWeeks, true);
        courses.add(course);
        return course;
    }

    public ArrayList<Course> listCourses() {
        return new ArrayList<>(courses);
    }

    public Course findCourseById(int courseId) {
        for (Course course : courses) {
            if (course.getId() != null && course.getId() == courseId) {
                return course;
            }
        }
        throw new EntityNotFoundException("Course " + courseId + " not found.");
    }

    public void setCourseActive(int courseId, boolean active) {
        findCourseById(courseId).setActive(active);
    }
}
