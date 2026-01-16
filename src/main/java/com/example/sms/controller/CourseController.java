package com.example.sms.controller;

import com.example.sms.model.Course;
import com.example.sms.service.CourseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    // @PostMapping
    @GetMapping("/add")
    public Course addCourse(@RequestParam String name) {
        return courseService.addCourse(name);
    }

    @GetMapping
    public List<Course> listCourses() {
        return courseService.getAllCourses();
    }

    // DELETE
    // @DeleteMapping("/{id}")
    @GetMapping("/delete/{id}")
    public void deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
    }
}