package com.nems.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nems.entity.Role;
import com.nems.entity.enums.RoleName;

public interface RoleRepository extends JpaRepository<Role, Long> {

	Optional<Role> findByRoleName(RoleName roleName);
}
