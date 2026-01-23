package com.example.sms.controller;

import com.example.sms.model.Student;
import com.example.sms.model.Course;
import com.example.sms.service.StudentService;
import com.example.sms.service.CourseService;

import java.util.List;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;
    private final CourseService courseService;

    public StudentController(StudentService studentService,
                             CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    @GetMapping("/add")
    public Student addStudent(@RequestParam String name,
                              @RequestParam String email) {
        return studentService.addStudent(name, email);
    }

    @GetMapping
    public List<Student> listStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("/delete/{id}")
    public void deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
    }

    @GetMapping("/{studentId}/enroll/{courseId}")
    public String enrollStudent(@PathVariable Long studentId,
                                @PathVariable Long courseId) {

        Course course = courseService.getCourseById(courseId);
        studentService.enrollStudentToCourse(studentId, course);

        return "Student enrolled successfully";
    }
}