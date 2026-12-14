package com.example.SpringSecuity_intro.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {



    @PostMapping
    public ResponseEntity<String> CreateUser(){

        return ResponseEntity.ok("user logined");
    }
    @GetMapping
    public ResponseEntity<String> getStudents(){

        return ResponseEntity.ok("student fetched successfully");
    }
    @PutMapping
    public ResponseEntity<String> updateUser(){

        return ResponseEntity.ok("user updated");
    }
    @DeleteMapping
    public ResponseEntity<String> deleteUser(){
        return ResponseEntity.ok("user deleted");
    }
    @GetMapping("/csrf")
    public CsrfToken GetToken(CsrfToken csrfToken){
        return csrfToken;
    }
}
