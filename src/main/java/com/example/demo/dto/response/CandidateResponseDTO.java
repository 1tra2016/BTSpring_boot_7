package com.example.demo.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class CandidateResponseDTO {
    private String fullName;
    private String email;
    private Integer age;
    private Integer yearsOfExperience;
}
