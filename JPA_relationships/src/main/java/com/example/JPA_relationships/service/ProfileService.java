package com.example.JPA_relationships.service;

import com.example.JPA_relationships.model.Profile;
import com.example.JPA_relationships.model.Student;
import com.example.JPA_relationships.model.User;
import com.example.JPA_relationships.repository.ProfileRepository;
import com.example.JPA_relationships.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class ProfileService {

    private UserRepository userRepository;
    private ProfileRepository profileRepository;

    public ProfileService(UserRepository userRepository, ProfileRepository profileRepository){
        this.userRepository=userRepository;
        this.profileRepository=profileRepository;
    }

    @Transactional
    public void saveProfile(Profile profile,long id){
        User user=userRepository.getUser(id);
        user.setProfile(profile);
        profile.setUser(user);
        profileRepository.SaveProfile(profile);
    }

    @Transactional
    public Profile getProfile(long id){
        return profileRepository.getProfile(id);
    }
    @Transactional
    public void CreateProfileWithStudent(Profile profile, String user) {
        User user1 = new User();
        user1.setName(user);
        user1.setProfile(profile);
        profile.setUser(user1);

        userRepository.saveUser(user1);
        profileRepository.SaveProfile(profile);

    }
}
