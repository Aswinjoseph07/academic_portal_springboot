package com.academicportal.results.controller;

import com.academicportal.results.dto.AcademicResultDTO;
import com.academicportal.results.dto.AcademicResultRequestDTO;
import com.academicportal.results.dto.InternalResultDTO;
import com.academicportal.results.service.AcademicResultService;
import com.academicportal.results.service.InternalResultService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/staff")
@RequiredArgsConstructor
public class StaffResultController {

    private final AcademicResultService academicService;
    private final InternalResultService internalService;

    @PreAuthorize("hasRole('STAFF')")
    @PostMapping("/academic-results")
    public ResponseEntity<?> createAcademic(@RequestBody AcademicResultRequestDTO dto) {
        return ResponseEntity.ok(academicService.save(dto));
    }

    @PreAuthorize("hasRole('STAFF')")
    @PutMapping("/academic-results/{id}/publish")
    public ResponseEntity<?> publish(@PathVariable Long id) {
        academicService.publish(id);
        return ResponseEntity.ok("Locked");
    }

    @PreAuthorize("hasRole('STAFF')")
    @GetMapping("/academic-results/{studentId}")
    public List<AcademicResultDTO> getStudentAcademic(@PathVariable Long studentId) {
        return academicService.getByStudentId(studentId);
    }

    @PreAuthorize("hasRole('STAFF')")
    @GetMapping("/internal-results/{studentId}")
    public List<InternalResultDTO> getStudentInternal(@PathVariable Long studentId) {
        return internalService.getByStudentId(studentId);
    }

    @PreAuthorize("hasRole('STAFF')")
    @PostMapping("/internal-results")
    public ResponseEntity<?> createInternal(@RequestBody InternalResultDTO dto) {
        return ResponseEntity.ok(internalService.save(dto));
    }
}
