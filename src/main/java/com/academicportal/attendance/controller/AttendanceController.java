package com.academicportal.attendance.controller;

import com.academicportal.attendance.dto.AttendanceRecordRequest;
import com.academicportal.attendance.dto.AttendanceSummaryResponse;
import com.academicportal.attendance.model.Attendance;
import com.academicportal.attendance.repository.AttendanceRepository;
import com.academicportal.attendance.service.AttendanceService;
import com.academicportal.auth.model.User;
import com.academicportal.auth.repository.UserRepository;
import com.academicportal.student.model.Student;
import com.academicportal.student.repository.StudentRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;
    private final AttendanceRepository attendanceRepository;
    private final UserRepository userRepository;
    private final StudentRepository studentRepository;

    public AttendanceController(AttendanceService attendanceService,
                                AttendanceRepository attendanceRepository,
                                UserRepository userRepository,
                                StudentRepository studentRepository) {
        this.attendanceService = attendanceService;
        this.attendanceRepository = attendanceRepository;
        this.userRepository = userRepository;
        this.studentRepository = studentRepository;
    }

    @PreAuthorize("hasRole('STAFF')")
    @PostMapping("/record")
    public ResponseEntity<Void> record(@Valid @RequestBody AttendanceRecordRequest request) {
        attendanceService.recordAttendance(request);
        return ResponseEntity.ok().build();
    }

    @PreAuthorize("hasRole('STAFF')")
    @GetMapping("/by-student/{studentId}")
    public ResponseEntity<List<Attendance>> byStudent(@PathVariable Long studentId) {
        return ResponseEntity.ok(attendanceRepository.findByStudentId(studentId));
    }

    @PreAuthorize("hasRole('STUDENT')")
    @GetMapping("/me/summary")
    public ResponseEntity<AttendanceSummaryResponse> mySummary(Authentication authentication) {
        String username = authentication.getName();
        User user = userRepository.findByUsername(username).orElseThrow();
        Student student = studentRepository.findByUserId(user.getId()).orElseThrow();
        return ResponseEntity.ok(attendanceService.getSummaryForStudent(student.getId()));
    }
}

