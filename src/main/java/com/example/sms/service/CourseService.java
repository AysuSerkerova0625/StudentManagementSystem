package com.example.sms.service;

import com.example.sms.exception.InvalidInputException;
import com.example.sms.exception.ResourceNotFoundException;
import com.example.sms.model.Course;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CourseService {

    private final List<Course> courses = new ArrayList<>();
    private Long idCounter = 1L;

    public Course addCourse(String name) {

        if (name == null || name.isBlank()) {
            throw new InvalidInputException("Course name cannot be empty");
        }

        Course course = new Course(idCounter++, name);
        courses.add(course);
        return course;
    }

    public List<Course> getAllCourses() {
        return courses;
    }

    public Course getCourseById(Long id) {
        return courses.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new ResourceNotFoundException("Course not found with id: " + id));
    }

    public void deleteCourse(Long id) {
        Course course = getCourseById(id);
        courses.remove(course);
    }
}