package com.example.Spring_data_jpa.service;

import com.example.Spring_data_jpa.model.Student;
import com.example.Spring_data_jpa.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.awt.print.Pageable;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    private StudentRepository studentRepository;
    public StudentService(StudentRepository studentRepository){
        this.studentRepository=studentRepository;
    }

    public void SaveStudent(Student student){
        studentRepository.save(student);
    }

    public Optional<Student> GetStudentBuyid(long id){
        return studentRepository.findById(id);
    }

    public List<Student> fetchAll(String name){

        Sort sort = Sort.by("age").and(Sort.by("name").ascending());
        Pageable pageable= (Pageable) PageRequest.of(0,2);
        Page<Student> studentList = studentRepository.findAll((org.springframework.data.domain.Pageable) pageable);
        for (Student student : studentList.getContent()){
            System.out.println(student);
        }
        return studentList.getContent();
    }
}
