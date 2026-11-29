package com.example.hibernate_internals.repository;

import com.example.hibernate_internals.model.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public class StudentRepository {
    @PersistenceContext
    private EntityManager entityManager;

    //create
    public void saveStudent(Student student){
        entityManager.persist(student);
    }

    //read
    public Student getStudentbyid(long id){
        Student s1=entityManager.find(Student.class,id);
        //entityManager.clear();
        return s1;
    }
    public void Detach(Student student){
        entityManager.detach(student);
    }
    public Student attachAgain(Student student){
        return entityManager.merge(student);
    }
    //delete
    public void deleteStudent(Student student){
        entityManager.remove(student);
    }
    public void flush(Student student){
        entityManager.flush();
    }
    public void savel(List<Student> students){
        int count = 0;
        for (Student student : students){
            if (count % 100 == 0){
                entityManager.flush();
                entityManager.clear();
//                entityManager.refresh(student);
            }
            entityManager.persist(student);
            count++;
        }
    }
}