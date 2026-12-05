package com.nems.security;

import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.nems.service.CustomUserDetailService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

	private final JwtService jwtService;
    private final CustomUserDetailService userDetailsService;
    private static final Logger logger = LoggerFactory.getLogger(JwtAuthenticationFilter.class);
    
	public JwtAuthenticationFilter(JwtService jwtService, CustomUserDetailService userDetailsService) {
		super();
		this.jwtService = jwtService;
		this.userDetailsService = userDetailsService;
	}
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		final String authHeader = request.getHeader("Authorization");
		if(authHeader==null || !authHeader.startsWith("Bearer ")) {
			filterChain.doFilter(request, response);
			return;
		}
		final String token = authHeader.substring(7);
		try {
			String username = jwtService.extractUserName(token);
			if(username!=null && SecurityContextHolder.getContext().getAuthentication() == null) {
				UserDetails userDetails = userDetailsService.loadUserByUsername(username);
				if(jwtService.isTokenValid(token, userDetails)) {
					UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
					authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
					SecurityContextHolder.getContext().setAuthentication(authentication);
				}
			}
			
		}catch (io.jsonwebtoken.ExpiredJwtException ex) {

		    logger.warn("JWT token expired");

		    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
		    response.setContentType(MediaType.APPLICATION_JSON_VALUE);

		    response.getWriter().write("""
		        {
		            "status": 401,
		            "error": "Unauthorized",
		            "message": "JWT token has expired. Please login again."
		        }
		        """);

		    return;

		} catch (io.jsonwebtoken.JwtException | IllegalArgumentException ex) {

			logger.warn("Invalid JWT token");

		    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
		    response.setContentType(MediaType.APPLICATION_JSON_VALUE);

		    response.getWriter().write("""
		        {
		            "status": 401,
		            "error": "Unauthorized",
		            "message": "Invalid JWT token. Please login again."
		        }
		        """);

		    return;
		}
		 filterChain.doFilter(request, response);		
	}
    
    
	
}
