package com.academicportal.student.service;

import com.academicportal.auth.model.Role;
import com.academicportal.auth.model.User;
import com.academicportal.auth.repository.RoleRepository;
import com.academicportal.auth.repository.UserRepository;
import com.academicportal.common.model.RoleName;
import com.academicportal.student.dto.StudentCreateRequest;
import com.academicportal.student.dto.StudentResponse;
import com.academicportal.student.dto.StudentUpdateRequest;
import com.academicportal.student.model.Student;
import com.academicportal.student.repository.StudentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public StudentService(StudentRepository studentRepository,
                          UserRepository userRepository,
                          RoleRepository roleRepository,
                          PasswordEncoder passwordEncoder) {
        this.studentRepository = studentRepository;
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public StudentResponse createStudent(StudentCreateRequest request) {
        Role studentRole = roleRepository.findByName(RoleName.ROLE_STUDENT)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Username already exists");
        }

        User user = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .roles(Set.of(studentRole))
                .build();
        userRepository.save(user);

        Student student = Student.builder()
                .user(user)
                .name(request.getName())
                .registerNumber(request.getRegisterNumber())
                .department(request.getDepartment())
                .academicYear(request.getAcademicYear())
                .phone(request.getPhone())
                .fatherName(request.getFatherName())
                .fatherPhone(request.getFatherPhone())
                .motherName(request.getMotherName())
                .Email(request.getEmail())
                .build();
        studentRepository.save(student);

        return toResponse(student);
    }

    @Transactional
    public StudentResponse updateStudent(Long id, StudentUpdateRequest request) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Student not found"));

        student.setName(request.getName());
        student.setRegisterNumber(request.getRegisterNumber());
        student.setDepartment(request.getDepartment());
        student.setAcademicYear(request.getAcademicYear());
        student.setPhone(request.getPhone());
        student.setFatherName(request.getFatherName());
        student.setFatherPhone(request.getFatherPhone());
        student.setMotherName(request.getMotherName());
        student.setEmail(request.getEmail());

        return toResponse(studentRepository.save(student));
    }

    @Transactional
    public void deleteStudent(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Student not found"));
        Long userId = student.getUser().getId();
        studentRepository.delete(student);
        userRepository.deleteById(userId);
    }

    @Transactional(readOnly = true)
    public List<StudentResponse> listStudents(Integer year, String search) {
        List<Student> students;
        if (year != null && search != null && !search.isBlank()) {
            students = studentRepository.findByAcademicYear(year).stream()
                    .filter(s -> s.getName().toLowerCase().contains(search.toLowerCase())
                            || s.getRegisterNumber().toLowerCase().contains(search.toLowerCase()))
                    .collect(Collectors.toList());
        } else if (year != null) {
            students = studentRepository.findByAcademicYear(year);
        } else if (search != null && !search.isBlank()) {
            students = studentRepository
                    .findByNameContainingIgnoreCaseOrRegisterNumberContainingIgnoreCase(search, search);
        } else {
            students = studentRepository.findAll();
        }

        return students.stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Optional<StudentResponse> getStudent(Long id) {
        return studentRepository.findById(id).map(this::toResponse);
    }

    @Transactional(readOnly = true)
    public Optional<StudentResponse> getStudentForUser(Long userId) {
        return studentRepository.findByUserId(userId).map(this::toResponse);
    }

    private StudentResponse toResponse(Student s) {
        return StudentResponse.builder()
                .id(s.getId())
                .name(s.getName())
                .registerNumber(s.getRegisterNumber())
                .department(s.getDepartment())
                .academicYear(s.getAcademicYear())
                .phone(s.getPhone())
                .fatherName(s.getFatherName())
                .fatherPhone(s.getFatherPhone())
                .motherName(s.getMotherName())
                .Email(s.getEmail())
                .build();
    }
}

