package com.nems.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.nems.service.BootstrapService;

@Configuration
public class DataInitializer {

	@Bean
	public CommandLineRunner initializeDatabase(BootstrapService bootstrapService,
			@Value("${app.bootstrap-admin.username}") String username,
			@Value("${app.bootstrap-admin.password}") String password
			) {
		return (args-> bootstrapService.initializeRolesAndAdmin(username, password) );
	}
	
}
