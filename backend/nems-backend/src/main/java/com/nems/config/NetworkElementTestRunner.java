package com.nems.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.nems.entity.NetworkElement;
import com.nems.entity.enums.NetworkElementType;
import com.nems.repository.NetworkElementRepository;
import com.nems.service.NetworkElementService;

import jakarta.transaction.Transactional;

@Configuration
public class NetworkElementTestRunner {

	private static final Logger logger = LoggerFactory.getLogger(NetworkElementTestRunner.class);
	
	@Bean
	@ConditionalOnProperty(name="app.ne-test.enabled", havingValue="true")	
	public CommandLineRunner testNetworkElementRegistration(NetworkElementService networkElementService,NetworkElementRepository networkElementRepository) {
		return args -> {
			String testIp = "192.168.0.2";
			if(!networkElementRepository.existsByIpAddress(testIp)) {
				NetworkElement ne = new NetworkElement();
				ne.setName("Test-Router");
				ne.setType(NetworkElementType.ROUTER);
                ne.setIpAddress(testIp);
                ne.setVendor("Cisco");
                ne.setModel("Test-Router-Model");
                ne.setLocation("Chennai");
                ne.setDescription("Test Network Element");

                networkElementService.registerNetworkElement(ne);
			} else {
				logger.info("Network Element already exists !");
			}
			
			
			//Retrieve saved network element			
			NetworkElement networkElementRead = networkElementService.findByIpAddress(testIp);
			logger.info("Retrieved NE ID: {}", networkElementRead.getId());
            logger.info("Retrieved NE Name: {}", networkElementRead.getName());
            logger.info("Retrieved NE IP: {}", networkElementRead.getIpAddress());
            logger.info("Protocol configuration count:"+networkElementRead.getProtocols().size());
		};
	}
	
	
	
}
