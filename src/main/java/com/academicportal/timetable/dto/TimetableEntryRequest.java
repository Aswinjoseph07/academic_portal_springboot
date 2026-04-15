package com.academicportal.timetable.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TimetableEntryRequest {

    @NotBlank
    private String department;

    @NotNull
    @Min(1)
    @Max(4)
    private Integer year;

    @NotNull
    @Min(0)
    @Max(6)
    private Integer dayOfWeek;

    @NotNull
    @Min(1)
    @Max(7)
    private Integer hourNumber;

    @NotBlank
    private String subjectName;
}

