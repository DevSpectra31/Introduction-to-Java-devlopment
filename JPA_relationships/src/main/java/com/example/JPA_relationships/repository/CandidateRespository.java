package com.example.JPA_relationships.repository;


import com.example.JPA_relationships.model.Candidate;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

@Repository
public class CandidateRespository {

    @PersistenceContext
    private EntityManager entityManager;
    public void SaveCandidate(Candidate candidate){
        entityManager.persist(candidate);
    }

    public Candidate getCandidate(long id){
        return entityManager.find(Candidate.class,id);
    }
}
