package com.academicportal.timetable.repository;

import com.academicportal.timetable.model.TimetableEntry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TimetableEntryRepository extends JpaRepository<TimetableEntry, Long> {

    List<TimetableEntry> findByDepartmentAndYear(String department, Integer year);
}

