package com.example.demo.service;

import com.example.demo.dto.request.CandidateCreateDTO;
import com.example.demo.entity.Candidate;
import com.example.demo.repository.CandidateRepository;
import lombok.Builder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CandidateService {
    @Autowired
    private CandidateRepository candidateRepository;

    public Candidate createCandidate(CandidateCreateDTO request){
        Candidate candidate = Candidate.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .age(request.getAge())
                .yearsOfExperience(request.getYearsOfExperience())
                .build();

        return candidateRepository.save(candidate);

    }
}
