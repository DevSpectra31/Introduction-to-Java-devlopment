package com.example.JPA_relationships.controller;

import com.example.JPA_relationships.model.Student;
import com.example.JPA_relationships.service.StudentService;
import jakarta.persistence.Id;
import jakarta.websocket.server.PathParam;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentService studentService;
    public StudentController(StudentService studentService){
        this.studentService=studentService;
    }
    @PostMapping("/{Id}")
    public ResponseEntity<String> createStudent(@RequestBody Student student,@PathVariable long Id){
        studentService.CreateStudent(student,Id);

        return ResponseEntity.ok("student created successfully");
    }

    @PostMapping("/withdepartment")
    public ResponseEntity<String> createStudentByDeptName(@RequestBody Student student,@RequestParam String DeptName){
        studentService.CreateStudentByDeptName(student,DeptName);

        return ResponseEntity.ok("student created successfully");
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable long id){
        Student student  = studentService.getStudentById(id);
        if (student ==  null){
           return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(student);
    }
}
