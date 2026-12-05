package com.nems.dto;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

import com.nems.entity.Role;

public class LoginResponse {

	private String username;
	private String token;
	private List<String> roles;
	private LocalDateTime expire;
	
	public LoginResponse(String username, String token, List<String> roles,LocalDateTime expire) {
		super();
		this.username = username;
		this.token = token;
		this.roles = roles;
		this.expire = expire;
	}
	
	 public String getToken() {
	        return token;
	    }

	    public String getUsername() {
	        return username;
	    }

	    public List<String> getRoles() {
	        return roles;
	    }
		
		public LocalDateTime getExpire() {
			return expire;
		}
	    
	    
	
}
