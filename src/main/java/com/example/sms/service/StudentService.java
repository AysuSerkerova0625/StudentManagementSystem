package com.example.sms.service;

import com.example.sms.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

    private final List<Student> students = new ArrayList<>();
    private Long idCounter = 1L;

    public Student addStudent(String name, String email) {
        Student student = new Student(idCounter++, name, email);
        students.add(student);
        return student;
    }

    public List<Student> getAllStudents() {
        return students;
    }

    public void deleteStudent(Long id) {
        students.removeIf(student -> student.getId().equals(id));
    }
}