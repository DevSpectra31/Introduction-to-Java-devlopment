package com.example.JPA_relationships.service;


import com.example.JPA_relationships.model.Candidate;
import com.example.JPA_relationships.model.Course;
import com.example.JPA_relationships.repository.CandidateRespository;
import com.example.JPA_relationships.repository.CourseRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class CandidateService {
    private CandidateRespository candidateRespository;
    private CourseRepository courseRepository;

    public CandidateService(CandidateRespository candidateRespository,CourseRepository courseRepository){
        this.candidateRespository=candidateRespository;
        this.courseRepository=courseRepository;
    }

    @Transactional
    public void SaveCandidate(Candidate candidate,String name){
        Course course= new Course();
        course.setName(name);
        course.getCandidates().add(candidate);
        candidate.getCourses().add(course);
        courseRepository.CreateCourse(course);
        candidateRespository.SaveCandidate(candidate);
    }

    @Transactional
    public Candidate getCandidate(long id){
        return candidateRespository.getCandidate(id);
    }
}
