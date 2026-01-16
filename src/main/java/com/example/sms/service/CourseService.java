package com.example.sms.service;

import com.example.sms.model.Course;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CourseService {

    private final List<Course> courses = new ArrayList<>();
    private Long idCounter = 1L;

    public Course addCourse(String courseName) {
        Course course = new Course(idCounter++, courseName);
        courses.add(course);
        return course;
    }

    public List<Course> getAllCourses() {
        return courses;
    }
    public void deleteCourse(Long id) {
        courses.removeIf(course -> course.getId().equals(id));
    }
}   