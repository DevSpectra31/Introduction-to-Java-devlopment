package com.example.JPA_relationships.repository;

import com.example.JPA_relationships.model.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {
    @PersistenceContext
    private EntityManager entityManager;

    public void saveUser(User user){
        entityManager.persist(user);
    }

    public User getUser(long id){
        return entityManager.find(User.class,id);
    }
}
