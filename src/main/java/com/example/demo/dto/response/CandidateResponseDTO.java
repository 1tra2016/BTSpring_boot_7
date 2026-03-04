package com.example.demo.dto.response;

import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class CandidateResponseDTO {
    private String fullName;
    private String email;
    private Integer age;
    private Integer yearsOfExperience;
    private String address;
    private String bio;
    private String phone;
}
