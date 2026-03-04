package com.example.demo.dto.request;

import jakarta.persistence.Column;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CandidateCreateDTO {

    @NotBlank(message = "Không được để trống")
    @Size(min = 1, max = 50, message = "Ít nhất một kí tự và tối đa 50 kí tự")
    private String fullName;

    @NotBlank(message = "Không được để trống")
    @Email(message="Email không hợp lệ")
    private String email;

    @NotNull(message = "Không được để trống")
    @Min(value= 18,message ="Tuổi phải lớn hơn hoặc bằng 18")
    private Integer age;

    @NotNull(message = "Không được để trống")
    @Min(value= 0,message ="Số năm kinh nghiệm không được âm")
    private Integer yearsOfExperience;

    @Pattern(
            regexp = "^(03|05|07|08|09)[0-9]{8}$",
            message = "Số điện thoại không hợp lệ"
    )
    @NotNull
    private String phone;
}
