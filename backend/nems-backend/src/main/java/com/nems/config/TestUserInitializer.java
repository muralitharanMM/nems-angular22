package com.nems.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.nems.entity.AppUser;
import com.nems.entity.Role;
import com.nems.entity.enums.RoleName;
import com.nems.repository.AppUserRepository;
import com.nems.repository.RoleRepository;

@Component
@Profile("dev")
public class TestUserInitializer implements CommandLineRunner {

	private static final Logger logger = LoggerFactory.getLogger(TestUserInitializer.class);
	private final AppUserRepository appUserRepository;
	private final RoleRepository roleRepository;
	private final PasswordEncoder passwordEnocder;
	
	@Value("${app.test-user.operator.password}")
	private String operator_password;
	
	@Value("${app.test-user.viewer.password}")
	private String viewer_password;
	
	public TestUserInitializer(AppUserRepository appUserRepository, RoleRepository roleRepository,
			PasswordEncoder passwordEnocder) {
		super();
		this.appUserRepository = appUserRepository;
		this.roleRepository = roleRepository;
		this.passwordEnocder = passwordEnocder;
	}
	@Override
	public void run(String... args) throws Exception {		
		createTestUser("operator",operator_password,RoleName.OPERATOR);//operator
		createTestUser("viewer",viewer_password,RoleName.VIEWER);//viewer
	}

	private void createTestUser(String userName, String password, RoleName roleName) {
		logger.info("THE PASS IS "+password);
		if(appUserRepository.existsByUsername(userName)) {
			logger.info("Test user '{}' already exists. Skipping creation.", userName);
            return;
		}
		if (password == null || password.isBlank()) {
            logger.warn("Password not configured for test user '{}'. Skipping creation.", userName);
            return;
        }
		Role role = roleRepository.findByRoleName(roleName).orElseThrow(() -> new IllegalStateException(
	                        "Role not found: " + roleName));
		
		AppUser user = new AppUser();
		user.setUsername(userName);
		user.setPasswordHash(password);
		user.getRoles().add(role);
		user.setEnabled(true);
		
		appUserRepository.save(user);
		logger.info("Test user '{}' created successfully with role '{}'.",userName, roleName);
		
	}
	
	
}
