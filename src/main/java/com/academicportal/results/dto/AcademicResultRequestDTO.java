package com.academicportal.results.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class AcademicResultRequestDTO {

    private Long studentId;
    private String year;
    private Integer semester;

    private List<ItemDTO> items;

    @Getter @Setter
    public static class ItemDTO {
        private Long subjectId;
        private String subjectCode;
        private String subjectName;
        private Integer credits;
        private String grade;
    }
}