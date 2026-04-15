package com.academicportal.circular.dto;

import com.academicportal.circular.model.CircularTargetType;
import lombok.Builder;
import lombok.Getter;

import java.time.Instant;

@Getter
@Builder
public class CircularResponse {

    private Long id;
    private String title;
    private String content;
    private CircularTargetType targetType;
    private Long targetStudentId;
    private Integer targetYear;
    private Instant createdAt;
    private boolean published;
}

