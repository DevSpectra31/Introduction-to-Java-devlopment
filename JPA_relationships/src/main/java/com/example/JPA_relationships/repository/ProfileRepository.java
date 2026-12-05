package com.example.JPA_relationships.repository;

import com.example.JPA_relationships.model.Profile;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.security.KeyStore;

@Repository
public class ProfileRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public void SaveProfile(Profile profile){
        entityManager.persist(profile);
    }

    public Profile getProfile(long id){
        return entityManager.find(Profile.class,id);
    }
}
