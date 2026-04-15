package com.academicportal.results.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InternalResultDTO{

    private Long studentId;
    private String year;
    private Integer semester;

    private String subjectCode;
    private String subjectName;

    private Double marksObtained;
    private Double totalMarks;

    private String testName;
}
