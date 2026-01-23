package com.example.sms.controller;

import com.example.sms.model.Student;
import com.example.sms.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Create a new student
    @PostMapping
    public Student addStudent(@RequestParam String name,
                              @RequestParam String email) {
        return studentService.addStudent(name, email);
    }

    // Get all students
    @GetMapping
    public List<Student> listStudents() {
        return studentService.getAllStudents();
    }

    // Get student by ID
    @GetMapping("/{id}")
    public Student getStudent(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    // Delete student by ID
    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
    }

    // Enroll student into course
    @PostMapping("/{studentId}/courses/{courseId}")
    public Student enrollStudent(@PathVariable Long studentId,
                                 @PathVariable Long courseId) {
        return studentService.enrollStudentToCourse(studentId, courseId);
    }
}