package com.example.sms.model;

import java.util.ArrayList;
import java.util.List;

public class Student {

    private Long id;
    private String name;
    private String email;

    // Relationship: Student -> Courses
    private List<Course> courses = new ArrayList<>();

    public Student(Long id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void enrollCourse(Course course) {
        courses.add(course);
    }
}