package com.academicportal.staff.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StaffCreateRequest {

    @NotBlank
    private String name;

    @NotBlank
    private String department;

    private String Email;

    @NotBlank
    private String username;

    @NotBlank
    private String password;
}

