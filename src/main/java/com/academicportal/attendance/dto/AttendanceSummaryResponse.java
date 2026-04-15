package com.academicportal.attendance.dto;

import lombok.Builder;
import lombok.Getter;

import java.util.Map;

@Getter
@Builder
public class AttendanceSummaryResponse {

    private long totalConductedHours;
    private long totalPresentHours;
    private long totalAbsentHours;
    private double attendancePercentage;

    // subjectCode -> percentage
    private Map<String, Double> subjectWisePercentage;
}

