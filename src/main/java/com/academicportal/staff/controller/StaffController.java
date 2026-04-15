package com.academicportal.staff.controller;

import com.academicportal.staff.dto.StaffCreateRequest;
import com.academicportal.staff.dto.StaffResponse;
import com.academicportal.staff.service.StaffService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/staff")
public class StaffController {

    private final StaffService staffService;

    public StaffController(StaffService staffService) {
        this.staffService = staffService;
    }

    @PostMapping("/register")
    public ResponseEntity<StaffResponse> register(@Valid @RequestBody StaffCreateRequest request) {
        return ResponseEntity.ok(staffService.registerStaff(request));
    }
}

