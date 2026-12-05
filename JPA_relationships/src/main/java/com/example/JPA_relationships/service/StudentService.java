package com.example.JPA_relationships.service;


import com.example.JPA_relationships.model.Department;
import com.example.JPA_relationships.model.Student;
import com.example.JPA_relationships.repository.DepartmentRepository;
import com.example.JPA_relationships.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StudentService {

    private StudentRepository studentRepository;
    private DepartmentRepository departmentRepository;
    public StudentService(StudentRepository studentRepository,DepartmentRepository departmentRepository){
        this.studentRepository=studentRepository;
        this.departmentRepository=departmentRepository;
    }


    @Transactional
    public void CreateStudent(Student student, long Id){

        Department department=departmentRepository.getDepartmentById(Id);
        student.setDepartment(department);
        department.getStudents().add(student);
        studentRepository.saveStudent(student);
    }

    @Transactional
    public void CreateStudentByDeptName(Student student, String deptName) {
        Department department = new Department();
        department.setName(deptName);
        department.getStudents().add(student);
        student.setDepartment(department);
        departmentRepository.saveDepartment(department);
        studentRepository.saveStudent(student);
    }

    @Transactional
    public Student getStudentById(long id) {
        return studentRepository.getStudentByid(id);
    }
}
