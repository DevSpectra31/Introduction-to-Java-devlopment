package com.example.Cascding_in_jpa_and_lazy_loading.service;

import com.example.Cascding_in_jpa_and_lazy_loading.model.Department;
import com.example.Cascding_in_jpa_and_lazy_loading.model.Student;
import com.example.Cascding_in_jpa_and_lazy_loading.repository.DepartmentRepository;
import com.example.Cascding_in_jpa_and_lazy_loading.repository.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

    private DepartmentRepository departmentRepository;
    private StudentRepository studentRepository;
    public DepartmentService(DepartmentRepository departmentRepository,StudentRepository studentRepository){
        this.departmentRepository=departmentRepository;
        this.studentRepository=studentRepository;
    }


    @Transactional
    public void SaveDepartment(Department department){
        Student s1 = new Student();
        s1.setName("Aditya");
        s1.setDepartment(department);
        Student s2 = new Student();
        s2.setName("Raj");
        s2.setDepartment(department);
        Student s3 = new Student();
        s3.setName("Rohan");
        s3.setDepartment(department);
        Student s4 = new Student();
        s4.setName("Raman");
        s4.setDepartment(department);
       // department.getStudents().addAll(List.of(s1,s2,s3,s4));
//        studentRepository.SaveStudent(s1);
//        studentRepository.SaveStudent(s2);
//        studentRepository.SaveStudent(s3);
//        studentRepository.SaveStudent(s4);
        departmentRepository.SaveDepartment(department);
    }

    @Transactional
    public Department GetDepartment(long id){
        return departmentRepository.GetDepartment(id);
    }

    @Transactional
    public void deleteDepartment(long id){
        Department department = departmentRepository.GetDepartment(id);
        if (department == null){
            throw new RuntimeException("department not found");
        }

        departmentRepository.RemoveDepartment(department);
    }
}
