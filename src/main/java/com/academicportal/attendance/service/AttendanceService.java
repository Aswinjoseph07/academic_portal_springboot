package com.academicportal.attendance.service;

import com.academicportal.attendance.dto.AttendanceRecordRequest;
import com.academicportal.attendance.dto.AttendanceSummaryResponse;
import com.academicportal.attendance.model.Attendance;
import com.academicportal.attendance.model.AttendanceStatus;
import com.academicportal.attendance.repository.AttendanceRepository;
import com.academicportal.student.model.Student;
import com.academicportal.student.repository.StudentRepository;
import com.academicportal.subject.model.Subject;
import com.academicportal.subject.repository.SubjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.DoubleSummaryStatistics;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final StudentRepository studentRepository;
    private final SubjectRepository subjectRepository;

    public AttendanceService(AttendanceRepository attendanceRepository,
                             StudentRepository studentRepository,
                             SubjectRepository subjectRepository) {
        this.attendanceRepository = attendanceRepository;
        this.studentRepository = studentRepository;
        this.subjectRepository = subjectRepository;
    }

    @Transactional
    public void recordAttendance(AttendanceRecordRequest request) {
        Subject subject = subjectRepository.findByCode(request.getSubjectCode())
                .orElseThrow(() -> new IllegalArgumentException("Subject not found"));

        for (AttendanceRecordRequest.StudentAttendanceStatus s : request.getStudents()) {
            Student student = studentRepository.findById(s.getStudentId())
                    .orElseThrow(() -> new IllegalArgumentException("Student not found: " + s.getStudentId()));

            Attendance attendance = Attendance.builder()
                    .student(student)
                    .subject(subject)
                    .date(request.getDate())
                    .hourNumber(request.getHourNumber())
                    .status(Boolean.TRUE.equals(s.getPresent()) ? AttendanceStatus.PRESENT : AttendanceStatus.ABSENT)
                    .build();
            attendanceRepository.save(attendance);
        }
    }

    @Transactional(readOnly = true)
    public AttendanceSummaryResponse getSummaryForStudent(Long studentId) {
        List<Attendance> records = attendanceRepository.findByStudentId(studentId);
        long total = records.size();
        long present = records.stream().filter(a -> a.getStatus() == AttendanceStatus.PRESENT).count();
        long absent = total - present;
        double percent = total == 0 ? 0.0 : (present * 100.0 / total);

        Map<String, List<Attendance>> bySubject = records.stream()
                .collect(Collectors.groupingBy(a -> a.getSubject().getCode()));

        Map<String, Double> subjectPercents = new HashMap<>();
        for (Map.Entry<String, List<Attendance>> entry : bySubject.entrySet()) {
            List<Attendance> list = entry.getValue();
            long subTotal = list.size();
            long subPresent = list.stream().filter(a -> a.getStatus() == AttendanceStatus.PRESENT).count();
            double subPercent = subTotal == 0 ? 0.0 : (subPresent * 100.0 / subTotal);
            subjectPercents.put(entry.getKey(), subPercent);
        }

        return AttendanceSummaryResponse.builder()
                .totalConductedHours(total)
                .totalPresentHours(present)
                .totalAbsentHours(absent)
                .attendancePercentage(percent)
                .subjectWisePercentage(subjectPercents)
                .build();
    }
}

