package com.example.JPA_relationships.controller;

import com.example.JPA_relationships.model.Course;
import com.example.JPA_relationships.service.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
    private CourseService courseService;

    public CourseController(CourseService courseService){
        this.courseService=courseService;
    }

    @PostMapping
    public ResponseEntity<String> SaveCourse(@RequestBody Course course, @RequestParam String candidate){
        courseService.CreateCourse(course,candidate);

        return ResponseEntity.ok("course created");
    }
}
