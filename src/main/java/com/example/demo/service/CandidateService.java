package com.example.demo.service;

import com.example.demo.dto.request.CandidateCreateDTO;
import com.example.demo.dto.request.CandidateUpdateDTO;
import com.example.demo.dto.response.CandidateResponseDTO;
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
                .phone(request.getPhone())
                .build();

        return candidateRepository.save(candidate);
    }

    public CandidateResponseDTO updateCandidate(Long id, CandidateUpdateDTO request) {

        Candidate candidate = candidateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Candidate not found"));

        candidate.setAddress(request.getAddress());
        candidate.setBio(request.getBio());

        Candidate updated = candidateRepository.save(candidate);

        return mapToResponseDTO(updated);
    }

    private CandidateResponseDTO mapToResponseDTO(Candidate candidate) {

        return new CandidateResponseDTO(
                candidate.getFullName(),
                candidate.getEmail(),
                candidate.getAge(),
                candidate.getYearsOfExperience(),
                candidate.getAddress(),
                candidate.getBio(),
                candidate.getPhone()
        );
    }
}
