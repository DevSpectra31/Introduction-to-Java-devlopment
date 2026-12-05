package com.example.JPA_relationships.controller;

import com.example.JPA_relationships.model.Profile;
import com.example.JPA_relationships.service.ProfileService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profiles")
public class ProfileController {
    private ProfileService profileService;
    public ProfileController(ProfileService profileService){
        this.profileService=profileService;
    }

    @PostMapping("/{id}")
    public ResponseEntity<String> CreateProfile(@RequestBody Profile profile,@PathVariable long id){
        profileService.saveProfile(profile,id);

        return ResponseEntity.ok("profile created sucessfully");
    }

    @PostMapping("/user")
    public ResponseEntity<String> CreateProfileWithStudent(@RequestBody Profile profile,@RequestParam String user){
        profileService.CreateProfileWithStudent(profile,user);
        return ResponseEntity.ok("profile created successfully");
    }
    @GetMapping("/{id}")
    public ResponseEntity<Profile> getProfile(@PathVariable long id){
        return ResponseEntity.ok(profileService.getProfile(id));
    }



}
