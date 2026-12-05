package com.nems.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nems.entity.AppUser;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {

	Optional<AppUser> findByUsername(String name);
	boolean existsByUsername(String name);
	
}
