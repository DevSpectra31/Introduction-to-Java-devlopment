package com.example.hibernate_internals.controller;


import com.example.hibernate_internals.model.Student;
import com.example.hibernate_internals.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.web.bind.annotation.*;

import java.util.function.LongFunction;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private  StudentService studentService;
    public StudentController(StudentService studentService){
        this.studentService=studentService;
    }
    @PostMapping
    public ResponseEntity<String> createStudent(@RequestBody Student student){
        studentService.savedStudent(student);
        return ResponseEntity.ok("student created successfully");
    }
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable long id){
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateStudent(@PathVariable long id,@RequestBody Student student){
        studentService.updateStudent(id,student);
        return ResponseEntity.ok("student updated successfully");
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable long id){
        studentService.deleteStudentById(id);
        return ResponseEntity.ok("student deleted");
    }
}
