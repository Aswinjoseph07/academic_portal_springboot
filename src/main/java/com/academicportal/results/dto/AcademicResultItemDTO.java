package com.academicportal.results.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AcademicResultItemDTO {

    private String subjectCode;
    private String subjectName;
    private Integer credits;
    private String grade;
}
