package com.academicportal.student.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentCreateRequest {

    @NotBlank
    private String name;

    @NotBlank
    private String registerNumber;

    @NotBlank
    private String department;

    @NotNull
    @Min(1)
    @Max(4)
    private Integer academicYear;

    private String phone;

    private String fatherName;

    private String fatherPhone;

    private String motherName;

    @NotBlank
    private String username;

    @NotBlank
    private String password;

    @Email
    private String Email;
}

