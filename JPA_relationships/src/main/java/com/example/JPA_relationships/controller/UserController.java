package com.example.JPA_relationships.controller;

import com.example.JPA_relationships.model.User;
import com.example.JPA_relationships.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private UserService userService;
    public UserController(UserService userService){
        this.userService=userService;
    }
    @PostMapping
    public ResponseEntity<String> createUser(@RequestBody User user){
        userService.CreateUser(user);
        return ResponseEntity.ok("User created successfully");
    }
    @PostMapping("/bio")
    public ResponseEntity<String> CreateUserWithBio(@RequestBody User user,@RequestParam String Bio){
        userService.CreateUserWithBio(user,Bio);
        return ResponseEntity.ok("user created");
    }
    @GetMapping("/{id}")
    public ResponseEntity<User>  getUserByid(@PathVariable long id){
        return ResponseEntity.ok(userService.getUser(id));
    }
}
