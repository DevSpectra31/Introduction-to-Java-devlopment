package com.example.JPA_relationships.repository;

import com.example.JPA_relationships.model.Course;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

@Repository
public class CourseRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public void CreateCourse(Course course){
        entityManager.persist(course);
    }

    public Course getCourse(long id){
        return entityManager.find(Course.class,id);
    }
}
