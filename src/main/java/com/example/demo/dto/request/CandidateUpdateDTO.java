package com.example.demo.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CandidateUpdateDTO {

    @NotBlank(message = "Address không đc trống")
    private String address;

    @Size(max = 200, message = "Bio phải dưới 200 kí tự")
    private String bio;
}