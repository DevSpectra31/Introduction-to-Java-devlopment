package com.example.hibernate_internals.service;


import com.example.hibernate_internals.model.Student;
import com.example.hibernate_internals.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    public StudentService(StudentRepository studentRepository){
        this.studentRepository=studentRepository;
    }

    @Transactional
    public void savedStudent(Student student){
        studentRepository.saveStudent(student);
    }

    @Transactional
    public Student getStudentById(long id){
        return studentRepository.getStudentbyid(id);
    }
    //    public List<Student> getAllStudents(){
//        return studentRepository.getStudent();
//    }
    @Transactional
    public void updateStudent(long id,Student studentreq){
        Student student1 = studentRepository.getStudentbyid(id);
//        studentRepository.Detach(student1);
//       student1 =  studentRepository.attachAgain(student1);
        student1.setName(studentreq.getName());
//        studentRepository.flush(student1);
        student1.setEmail(studentreq.getEmail());
//        studentRepository.flush(student1);
        student1.setAge(studentreq.getAge());
//        studentRepository.flush(student1);
    }

    @Transactional
    public void deleteStudentById(long id){
        Student student=studentRepository.getStudentbyid(id);
        if (student == null){
            throw new RuntimeException("student not found");
        }

        studentRepository.deleteStudent(student);
    }
}