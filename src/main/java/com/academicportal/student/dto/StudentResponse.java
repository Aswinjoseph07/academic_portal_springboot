package com.academicportal.student.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class StudentResponse {

    private Long id;
    private String name;
    private String registerNumber;
    private String department;
    private Integer academicYear;
    private String phone;
    private String fatherName;
    private String fatherPhone;
    private String motherName;
    private String Email;
}

