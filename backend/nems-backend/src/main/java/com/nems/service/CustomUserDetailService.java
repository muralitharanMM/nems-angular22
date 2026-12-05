package com.nems.service;

import java.util.List;
import java.util.Optional;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.nems.entity.AppUser;
import com.nems.repository.AppUserRepository;

import jakarta.transaction.Transactional;

@Service
public class CustomUserDetailService implements UserDetailsService {

	private final AppUserRepository appUserRepository;
	
	
	public CustomUserDetailService(AppUserRepository appUserRepository) {
		super();
		this.appUserRepository = appUserRepository;
	}


	@Override
	@Transactional
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		
		//Find user name
		AppUser appUser = appUserRepository.findByUsername(username).orElseThrow(()->new UsernameNotFoundException("User not found: " + username));
		
		//convert database roles into spring security authorities
		List<SimpleGrantedAuthority> authorities = appUser.getRoles().stream().map(role->new SimpleGrantedAuthority("ROLE_" + role.getRoleName().name())).toList();
				
		return User.builder()
				.username(username)
				.password(appUser.getPasswordHash())
				.authorities(authorities)
				.disabled(!appUser.isEnabled())
				.build();
	}

}
