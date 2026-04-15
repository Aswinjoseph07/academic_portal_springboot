package com.academicportal.timetable.service;

import com.academicportal.timetable.dto.TimetableEntryRequest;
import com.academicportal.timetable.model.TimetableEntry;
import com.academicportal.timetable.repository.TimetableEntryRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class TimetableService {

    private final TimetableEntryRepository timetableEntryRepository;

    public TimetableService(TimetableEntryRepository timetableEntryRepository) {
        this.timetableEntryRepository = timetableEntryRepository;
    }

    @Transactional
    public TimetableEntry saveEntry(TimetableEntryRequest request) throws ResponseStatusException {
        TimetableEntry entry = TimetableEntry.builder()
                .department(request.getDepartment())
                .year(request.getYear())
                .dayOfWeek(request.getDayOfWeek())
                .hourNumber(request.getHourNumber())
                .subjectName(request.getSubjectName())
                .build();

        return timetableEntryRepository.save(entry);
    }

    @Transactional(readOnly = true)
    public List<TimetableEntry> listForDepartmentYear(String department, Integer year) {
        return timetableEntryRepository.findByDepartmentAndYear(department, year);
    }
}

