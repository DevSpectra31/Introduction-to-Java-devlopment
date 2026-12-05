package com.example.JPA_relationships.service;


import com.example.JPA_relationships.model.Profile;
import com.example.JPA_relationships.model.User;
import com.example.JPA_relationships.repository.ProfileRepository;
import com.example.JPA_relationships.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private UserRepository userRepository;
    private ProfileRepository profileRepository;

    public UserService(UserRepository userRepository,ProfileRepository profileRepository){
        this.userRepository=userRepository;
        this.profileRepository=profileRepository;
    }

    @Transactional
    public void CreateUser(User user){
        userRepository.saveUser(user);
    }

    @Transactional
    public void CreateUserWithBio(User user,String bio){
        Profile profile = new Profile();
        profile.setBio(bio);
        profile.setUser(user);
        profileRepository.SaveProfile(profile);
        userRepository.saveUser(user);
    }

    @Transactional
    public User getUser(long id){
        return userRepository.getUser(id);
    }


}
