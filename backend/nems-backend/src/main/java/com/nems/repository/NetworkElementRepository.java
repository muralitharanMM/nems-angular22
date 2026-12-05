package com.nems.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nems.entity.NetworkElement;

public interface NetworkElementRepository extends JpaRepository<NetworkElement, Long> {

	Optional<NetworkElement> findByIpAddress(String ipAddress);

    boolean existsByIpAddress(String ipAddress);

    List<NetworkElement> findByNameContainingIgnoreCase(String name);
}
