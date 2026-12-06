package com.example.Cascding_in_jpa_and_lazy_loading.repository;

import com.example.Cascding_in_jpa_and_lazy_loading.model.Department;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

@Repository
public class DepartmentRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public void SaveDepartment(Department department){
        entityManager.persist(department);
    }
    public Department GetDepartment(long id){
        return entityManager.find(Department.class,id);
    }
    public void RemoveDepartment(Department department){
        entityManager.remove(department);
    }
}
