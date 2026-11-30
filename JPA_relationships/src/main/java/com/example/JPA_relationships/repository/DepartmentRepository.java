package com.example.JPA_relationships.repository;


import com.example.JPA_relationships.model.Department;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

@Repository
public class DepartmentRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public void saveDepartment(Department department){
        entityManager.persist(department);
    }

    public Department getDepartmentById(long id){
        return entityManager.find(Department.class,id);
    }
}
