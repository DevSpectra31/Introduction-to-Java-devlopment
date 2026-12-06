package com.example.Cascding_in_jpa_and_lazy_loading.controller;

import com.example.Cascding_in_jpa_and_lazy_loading.model.Student;
import com.example.Cascding_in_jpa_and_lazy_loading.repository.StudentRepository;
import com.example.Cascding_in_jpa_and_lazy_loading.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private StudentService studentService;
    public StudentController(StudentService studentService){
        this.studentService=studentService;
    }
    @PostMapping
    public ResponseEntity<String> SaveStudent(@RequestBody Student student){
        studentService.SaveStudent(student);
        return ResponseEntity.ok("student saved");
    }
    @GetMapping("/{id}")
    public ResponseEntity<Student> GetStudent(@PathVariable long id){
        return ResponseEntity.ok(studentService.getStudent(id));
    }
}
