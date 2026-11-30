package com.example.JPA_relationships.service;

import com.example.JPA_relationships.model.Department;
import com.example.JPA_relationships.model.Student;
import com.example.JPA_relationships.repository.DepartmentRepository;
import com.example.JPA_relationships.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DepartmentService {
    private DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository){
        this.departmentRepository=departmentRepository;
    }

    @Transactional
    public void createDepartment(Department department) {
        departmentRepository.saveDepartment(department);
    }

    @Transactional
    public Department getDepartmentById(long id){
        return departmentRepository.getDepartmentById(id);
    }
}
