package com.academicportal.staff.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class StaffResponse {

    private Long id;
    private String name;
    private String department;
    private String Email;
    private String username;
}

