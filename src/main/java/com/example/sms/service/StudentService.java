package com.example.sms.service;

import com.example.sms.exception.InvalidInputException;
import com.example.sms.exception.ResourceNotFoundException;
import com.example.sms.model.Course;
import com.example.sms.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

    private final List<Student> students = new ArrayList<>();
    private Long idCounter = 1L;

    public Student addStudent(String name, String email) {

        if (name == null || name.isBlank()) {
            throw new InvalidInputException("Student name cannot be empty");
        }

        Student student = new Student(idCounter++, name, email);
        students.add(student);
        return student;
    }

    public List<Student> getAllStudents() {
        return students;
    }

    public Student getStudentById(Long id) {
        return students.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student not found with id: " + id));
    }

    public void deleteStudent(Long id) {
        Student student = getStudentById(id);
        students.remove(student);
    }

    // NEW: enroll student into course
    public void enrollStudentToCourse(Long studentId, Course course) {
        Student student = getStudentById(studentId);
        student.enrollCourse(course);
    }
}