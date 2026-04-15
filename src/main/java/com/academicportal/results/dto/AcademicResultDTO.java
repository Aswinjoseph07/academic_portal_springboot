package com.academicportal.results.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AcademicResultDTO {

    private Integer semester;
    private Float gpa;
    private List<AcademicResultItemDTO> items;
}
