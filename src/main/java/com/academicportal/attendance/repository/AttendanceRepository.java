package com.academicportal.attendance.repository;

import com.academicportal.attendance.model.Attendance;
import com.academicportal.attendance.model.AttendanceStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

    List<Attendance> findByStudentId(Long studentId);

    @Query("select count(a) from Attendance a where a.student.id = :studentId")
    long countByStudent(@Param("studentId") Long studentId);

    @Query("select count(a) from Attendance a where a.student.id = :studentId and a.status = :status")
    long countByStudentAndStatus(@Param("studentId") Long studentId, @Param("status") AttendanceStatus status);

    @Query("select a from Attendance a where a.student.id = :studentId and a.date between :start and :end")
    List<Attendance> findByStudentAndDateRange(@Param("studentId") Long studentId,
                                               @Param("start") LocalDate start,
                                               @Param("end") LocalDate end);
}

