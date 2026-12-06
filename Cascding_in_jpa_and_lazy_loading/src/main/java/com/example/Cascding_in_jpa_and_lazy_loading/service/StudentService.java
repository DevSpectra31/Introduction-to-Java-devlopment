package com.example.Cascding_in_jpa_and_lazy_loading.service;

import com.example.Cascding_in_jpa_and_lazy_loading.model.Department;
import com.example.Cascding_in_jpa_and_lazy_loading.model.Profile;
import com.example.Cascding_in_jpa_and_lazy_loading.model.Student;
import com.example.Cascding_in_jpa_and_lazy_loading.repository.DepartmentRepository;
import com.example.Cascding_in_jpa_and_lazy_loading.repository.ProfileRepository;
import com.example.Cascding_in_jpa_and_lazy_loading.repository.StudentRepository;
import jakarta.persistence.ElementCollection;
import jakarta.transaction.Transactional;
import org.apache.catalina.webresources.ClasspathURLStreamHandler;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private StudentRepository studentRepository;
    private DepartmentRepository departmentRepository;
    private ProfileRepository profileRepository;
    public StudentService(StudentRepository studentRepository, DepartmentRepository departmentRepository, ProfileRepository profileRepository){
        this.studentRepository=studentRepository;
        this.departmentRepository=departmentRepository;
        this.profileRepository=profileRepository;
    }

    @Transactional
    public void SaveStudent(Student student){
        Department department=new Department();
        Profile profile = new Profile();
        department.setName("CSE");
        profile.setBio("First day");
        departmentRepository.SaveDepartment(department);
        profileRepository.SaveProfile(profile);
        student.setProfile(profile);
        student.setDepartment(department);
        studentRepository.SaveStudent(student);

    }

    @Transactional
    @EntityGraph()
    public Student getStudent(long id){
        Student s1 =  studentRepository.getStudent(id);

        System.out.println("Lazily fetched Student");

        Department d1 = s1.getDepartment();

        System.out.println("Lazily fetched Department");

        Profile p1 = s1.getProfile();

        System.out.println("Lazily fetched Profile");
        System.out.println("student : "+s1);
        return studentRepository.getStudent(id);
    }
}
