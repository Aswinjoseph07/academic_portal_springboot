package com.academicportal.auth.repository;

import com.academicportal.auth.model.Role;
import com.academicportal.common.model.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {

    Optional<Role> findByName(RoleName name);
}

