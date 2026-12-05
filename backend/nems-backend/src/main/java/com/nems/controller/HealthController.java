package com.nems.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200")
public class HealthController {

	private static final Logger logger = LoggerFactory.getLogger(HealthController.class);
	
	@GetMapping("/health")
	public ResponseEntity<String> healthCheckup(){
		logger.info("NEMS health check request received ");
		return ResponseEntity.ok("Backend is running successfully");
	}
	
}
