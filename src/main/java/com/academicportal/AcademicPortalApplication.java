package com.academicportal;

import com.academicportal.auth.model.Role;
import com.academicportal.auth.model.User;
import com.academicportal.auth.repository.RoleRepository;
import com.academicportal.auth.repository.UserRepository;
import com.academicportal.common.model.RoleName;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@SpringBootApplication
public class AcademicPortalApplication {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AcademicPortalApplication(RoleRepository roleRepository,
                                     UserRepository userRepository,
                                     PasswordEncoder passwordEncoder) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public static void main(String[] args) {
        SpringApplication.run(AcademicPortalApplication.class, args);
    }

    @EventListener(ApplicationReadyEvent.class)
    public void seedDefaultData() {
        Role staffRole = roleRepository.findByName(RoleName.ROLE_STAFF)
                .orElseGet(() -> roleRepository.save(Role.builder().name(RoleName.ROLE_STAFF).build()));
        roleRepository.findByName(RoleName.ROLE_STUDENT)
                .orElseGet(() -> roleRepository.save(Role.builder().name(RoleName.ROLE_STUDENT).build()));

        if (!userRepository.existsByUsername("admin")) {
            User admin = User.builder()
                    .username("admin")
                    .password(passwordEncoder.encode("admin123"))
                    .roles(Set.of(staffRole))
                    .build();
            userRepository.save(admin);
        }
    }
}

