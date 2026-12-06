package com.example.Cascding_in_jpa_and_lazy_loading.repository;

import com.example.Cascding_in_jpa_and_lazy_loading.model.Profile;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

@Repository
public class ProfileRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public void SaveProfile(Profile profile){
        entityManager.persist(profile);
    }
}
