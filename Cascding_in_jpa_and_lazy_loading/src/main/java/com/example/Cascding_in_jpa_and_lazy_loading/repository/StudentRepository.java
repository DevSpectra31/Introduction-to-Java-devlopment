package com.example.Cascding_in_jpa_and_lazy_loading.repository;

import com.example.Cascding_in_jpa_and_lazy_loading.model.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

@Repository
public class StudentRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public  void SaveStudent(Student student){
        entityManager.persist(student);
    }

    public Student getStudent(long id){
        return entityManager.find(Student.class,id);
    }

}
