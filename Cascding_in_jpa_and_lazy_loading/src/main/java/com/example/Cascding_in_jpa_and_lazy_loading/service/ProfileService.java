package com.example.Cascding_in_jpa_and_lazy_loading.service;

import com.example.Cascding_in_jpa_and_lazy_loading.model.Profile;
import com.example.Cascding_in_jpa_and_lazy_loading.repository.ProfileRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class ProfileService {
    private ProfileRepository profileRepository;

    public ProfileService(ProfileRepository profileRepository){
        this.profileRepository=profileRepository;
    }

    @Transactional
    public void SaveProfile(Profile profile){
        profileRepository.SaveProfile(profile);
    }

}
