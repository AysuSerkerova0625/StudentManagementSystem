package com.example.sms.model;

public class Course {

    private Long id;
    private String courseName;

    public Course(Long id, String courseName) {
        this.id = id;
        this.courseName = courseName;
    }

    public Long getId() {
        return id;
    }

    public String getCourseName() {
        return courseName;
    }
}