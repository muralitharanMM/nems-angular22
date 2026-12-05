package com.nems.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.nems.dto.NetworkElementRequest;
import com.nems.dto.NetworkElementResponse;
import com.nems.dto.ProtocolConfigurationResponse;
import com.nems.entity.NetworkElement;
import com.nems.entity.ProtocolConfiguration;

@Service
public class NetworkElementMapper {
	
	private static final Logger logger = LoggerFactory.getLogger(NetworkElementMapper.class);

	 public NetworkElement toEntity(NetworkElementRequest request) {

	        NetworkElement entity = new NetworkElement();

	        entity.setName(request.getName());
	        entity.setType(request.getType());
	        entity.setIpAddress(request.getIpAddress());
	        entity.setVendor(request.getVendor());
	        entity.setModel(request.getModel());
	        entity.setLocation(request.getLocation());
	        entity.setDescription(request.getDescription());

	        if (request.getStatus() != null) {
	            entity.setStatus(request.getStatus());
	        }
	        
	        ProtocolConfiguration protocol = new ProtocolConfiguration();
	        protocol.setProtocolType(request.getProtocolType());
	        protocol.setSnmpVersion(request.getSnmpVersion());
	        protocol.setPort(request.getPort()!=null? request.getPort() : 161);
	        protocol.setRetryCount(request.getRetryCount() != null ? request.getRetryCount() : 3);
	        protocol.setTimeoutMs(request.getTimeoutMs() != null ? request.getTimeoutMs() : 5000);
	        protocol.setEnabled(request.getEnabled() != null ? request.getEnabled():true);
	        logger.info("protocol updation happens");
	        entity.addProtocol(protocol);

	        return entity;
	    }

	    public NetworkElementResponse toResponse(NetworkElement entity) {

	        NetworkElementResponse response = new NetworkElementResponse();

	        response.setId(entity.getId());
	        response.setName(entity.getName());
	        response.setType(entity.getType());
	        response.setIpAddress(entity.getIpAddress());
	        response.setVendor(entity.getVendor());
	        response.setModel(entity.getModel());
	        response.setLocation(entity.getLocation());
	        response.setDescription(entity.getDescription());
	        response.setStatus(entity.getStatus());
	        response.setCreatedAt(entity.getCreatedAt());
	        response.setUpdatedAt(entity.getUpdatedAt());

	        List<ProtocolConfigurationResponse> protocols = entity.getProtocols().stream().map(this::toProtocolResponse).toList();

	        response.setProtocols(protocols);

	        return response;
	    }

	    private ProtocolConfigurationResponse toProtocolResponse(ProtocolConfiguration entity) {

	        ProtocolConfigurationResponse response = new ProtocolConfigurationResponse();

	        response.setId(entity.getId());
	        response.setProtocolType(entity.getProtocolType());
	        response.setSnmpVersion(entity.getSnmpVersion());
	        response.setPort(entity.getPort());
	        response.setTimeoutMs(entity.getTimeoutMs());
	        response.setRetryCount(entity.getRetryCount());
	        response.setEnabled(entity.isEnabled());

	        return response;
	    }
	    
}
