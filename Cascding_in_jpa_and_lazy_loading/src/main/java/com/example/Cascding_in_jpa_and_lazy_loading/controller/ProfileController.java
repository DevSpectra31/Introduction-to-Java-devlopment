package com.example.Cascding_in_jpa_and_lazy_loading.controller;

import com.example.Cascding_in_jpa_and_lazy_loading.model.Profile;
import com.example.Cascding_in_jpa_and_lazy_loading.service.ProfileService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/profiles")
public class ProfileController {
    private ProfileService profileService;
    public ProfileController(ProfileService profileService){
        this.profileService=profileService;
    }
    @PostMapping
    public ResponseEntity<String> SaveProfile(@RequestBody Profile profile){
        profileService.SaveProfile(profile);
        return ResponseEntity.ok("profile saved");
    }
}
