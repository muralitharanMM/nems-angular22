package com.nems.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nems.entity.ProtocolConfiguration;

public interface ProtocolConfigurationRepository extends JpaRepository<ProtocolConfiguration, Long> {
	List<ProtocolConfiguration> findByNetworkElement_Id(Long networkElementId);
}
