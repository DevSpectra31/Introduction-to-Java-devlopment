package com.example.JPA_relationships.controller;

import com.example.JPA_relationships.model.Candidate;
import com.example.JPA_relationships.service.CandidateService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/candidate")
public class CandidateController {
    private CandidateService candidateService;

    public CandidateController(CandidateService candidateService){
        this.candidateService = candidateService;
    }
    @PostMapping
    public ResponseEntity<String> createCandidate(@RequestBody Candidate candidate , @RequestParam String  course){
        candidateService.SaveCandidate(candidate,course);
        return ResponseEntity.ok("candidature is created");
    }
    @GetMapping("/{id}")
    public ResponseEntity<Candidate> getCandidate(@PathVariable long id){
        return ResponseEntity.ok(candidateService.getCandidate(id));
    }
}
