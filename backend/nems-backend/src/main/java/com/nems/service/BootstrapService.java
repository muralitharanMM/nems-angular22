package com.nems.service;

import java.util.HashSet;
import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.nems.entity.AppUser;
import com.nems.entity.Role;
import com.nems.entity.enums.RoleName;
import com.nems.repository.AppUserRepository;
import com.nems.repository.RoleRepository;

import jakarta.transaction.Transactional;



@Service
public class BootstrapService {

	private static final Logger logger = LoggerFactory.getLogger(BootstrapService.class);
	private final AppUserRepository appUserRepository;
	private final RoleRepository roleRepository;
	private final PasswordEncoder passwordEncoder;
	
	public BootstrapService(PasswordEncoder passwordEncoder,RoleRepository roleRepository,AppUserRepository appUserRepository) {
		this.appUserRepository = appUserRepository;
		this.roleRepository = roleRepository;
		this.passwordEncoder = passwordEncoder;			
	}
	
	@Transactional
	public void initializeRolesAndAdmin(String username, String password) {
		// Step 1: Create the default roles if they do not already exist
		for(RoleName roleName : RoleName.values()) {
			if(roleRepository.findByRoleName(roleName).isEmpty()) {
				Role role = new Role();
				role.setRoleName(roleName);
				roleRepository.save(role);
				logger.info("Create application role {} ",roleName);
			}
		}
	
		// Step 2: Do not create an administrator without a supplied password
		if(password == null || password.isBlank()) {
			logger.warn(
	                "Bootstrap administrator was not created. "
	                + "Set APP_BOOTSTRAP_ADMIN_PASSWORD to create it."
	            );
	            return;
		}
		Role adminRole = roleRepository.findByRoleName(RoleName.ADMIN).orElseThrow(()->new IllegalStateException("ADMIN role was not created"));
		
		AppUser admin = appUserRepository.findByUsername(username)
						.orElseGet(()->{
							AppUser newAdmin = new AppUser();
							newAdmin.setUsername(username);
							newAdmin.setPasswordHash(passwordEncoder.encode(password));							
							newAdmin.setEnabled(true);
							logger.info("Creating initial administrator account");
		                    return newAdmin;
						});
		// Step 3: Assign ADMIN role if it is not already assigned.
		Set<Role> roles = admin.getRoles();
		if(roles==null) {
			roles = new HashSet<>();
		}
		boolean alreadyAdmin = roles.stream().anyMatch(role->role.getRoleName()==RoleName.ADMIN);
		if(!alreadyAdmin) {
			roles.add(adminRole);
			admin.setRoles(roles);
			appUserRepository.save(admin);
			logger.info("ADMIN role assigned to bootstrap administrator");
		} else {
			 logger.info("Bootstrap administrator already has ADMIN role");
		}
	}
	
}
