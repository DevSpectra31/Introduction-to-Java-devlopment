package com.example.JPA_relationships.service;

import com.example.JPA_relationships.model.Candidate;
import com.example.JPA_relationships.model.Course;
import com.example.JPA_relationships.repository.CandidateRespository;
import com.example.JPA_relationships.repository.CourseRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class CourseService {

    private CourseRepository courseRepository;
    private CandidateRespository candidateRespository;

    public CourseService(CourseRepository courseRepository,CandidateRespository candidateRespository){
        this.courseRepository=courseRepository;
        this.candidateRespository=candidateRespository;
    }

    @Transactional
    public void CreateCourse(Course course,String name){
        Candidate candidate = new Candidate();
        candidate.setName(name);
        candidate.getCourses().add(course);
        course.getCandidates().add(candidate);
        candidateRespository.SaveCandidate(candidate);
        courseRepository.CreateCourse(course);
    }

    @Transactional
    public Course GetCourse(long id){
        return courseRepository.getCourse(id);
    }
}
