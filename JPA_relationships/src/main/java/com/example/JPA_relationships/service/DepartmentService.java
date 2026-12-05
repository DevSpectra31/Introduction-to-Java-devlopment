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
    private StudentRepository studentRepository;

    public DepartmentService(DepartmentRepository departmentRepository,StudentRepository studentRepository){
        this.departmentRepository=departmentRepository;
        this.studentRepository=studentRepository;
    }

    @Transactional
    public void createDepartment(Department department) {
        departmentRepository.saveDepartment(department);
    }

    @Transactional
    public void createDepartmentWithStudent(Department department,String StudentName){
        Student student = new Student();
        student.setName(StudentName);
        student.setDepartment(department);
        department.getStudents().add(student);
        studentRepository.saveStudent(student);
        departmentRepository.saveDepartment(department);
    }

    @Transactional
    public Department getDepartmentById(long id){
        return departmentRepository.getDepartmentById(id);
    }
}
