package com.example.Spring_data_jpa.controller;

import com.example.Spring_data_jpa.model.Student;
import com.example.Spring_data_jpa.repository.StudentRepository;
import com.example.Spring_data_jpa.service.StudentService;
import org.hibernate.result.NoMoreReturnsException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<String> CreateStudent(@RequestBody Student student) {
        studentService.SaveStudent(student);
        return ResponseEntity.ok("Student saved");
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<Student>> GetStudent(@PathVariable long id) {
        return ResponseEntity.ok(studentService.GetStudentBuyid(id));
    }
    @GetMapping("/name/{name}")
    public ResponseEntity<List<Student>> FetchByName(@PathVariable String name){
        List<Student> studentList = studentService.fetchAll(name);
        return ResponseEntity.ok(studentList);
    }
}
