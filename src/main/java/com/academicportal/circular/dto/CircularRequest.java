package com.academicportal.circular.dto;

import com.academicportal.circular.model.CircularTargetType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
public class CircularRequest {

    @NotBlank
    private String title;

    @NotBlank
    private String content;

    @NotNull
    private CircularTargetType targetType;

    private Long targetStudentId;

    private Integer targetYear;
}

