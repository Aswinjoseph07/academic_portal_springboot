package com.academicportal.staff.service;

import com.academicportal.auth.model.Role;
import com.academicportal.auth.model.User;
import com.academicportal.auth.repository.RoleRepository;
import com.academicportal.auth.repository.UserRepository;
import com.academicportal.common.model.RoleName;
import com.academicportal.staff.dto.StaffCreateRequest;
import com.academicportal.staff.dto.StaffResponse;
import com.academicportal.staff.model.Staff;
import com.academicportal.staff.repository.StaffRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Service
public class StaffService {

    private final StaffRepository staffRepository;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public StaffService(StaffRepository staffRepository,
                        UserRepository userRepository,
                        RoleRepository roleRepository,
                        PasswordEncoder passwordEncoder) {
        this.staffRepository = staffRepository;
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public StaffResponse registerStaff(StaffCreateRequest request) {
        Role staffRole = roleRepository.findByName(RoleName.ROLE_STAFF)
                .orElseThrow(() -> new IllegalStateException("ROLE_STAFF not configured"));

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new IllegalArgumentException("Username already exists");
        }

        if (!request.getPassword().startsWith("admin")) {
            throw new IllegalArgumentException("Password must start with 'admin'");
        }

        User user = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .roles(Set.of(staffRole))
                .build();
        userRepository.save(user);

        Staff staff = Staff.builder()
                .user(user)
                .name(request.getName())
                .department(request.getDepartment())
                .Email(request.getEmail())
                .build();
        staffRepository.save(staff);

        return StaffResponse.builder()
                .id(staff.getId())
                .name(staff.getName())
                .department(staff.getDepartment())
                .Email(staff.getEmail())
                .username(user.getUsername())
                .build();
    }
}

