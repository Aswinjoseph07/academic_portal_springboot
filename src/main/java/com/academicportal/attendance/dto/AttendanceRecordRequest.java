package com.academicportal.attendance.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
public class AttendanceRecordRequest {

    @NotNull
    private LocalDate date;

    @NotNull
    @Min(1)
    @Max(7)
    private Integer hourNumber;

    @NotBlank
    private String subjectCode;

    @NotNull
    private List<StudentAttendanceStatus> students;

    @Getter
    @Setter
    public static class StudentAttendanceStatus {
        @NotNull
        private Long studentId;

        @NotNull
        private Boolean present;
    }
}

