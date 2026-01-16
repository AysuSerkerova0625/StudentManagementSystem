package com.example.sms.controller;

import com.example.sms.model.Student;
import com.example.sms.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // @PostMapping
    @GetMapping("/add")
    public Student addStudent(@RequestParam String name,
                              @RequestParam String email) {
        return studentService.addStudent(name, email);
    }

    @GetMapping
    public List<Student> listStudents() {
        return studentService.getAllStudents();
    }

    // @DeleteMapping("/{id}")
    @GetMapping("/delete/{id}")
    public void deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
    }
}