package com.example.sms.repository;

import com.example.sms.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    // Optional: add custom queries, e.g.,
    // Optional<Course> findByTitle(String title);
}