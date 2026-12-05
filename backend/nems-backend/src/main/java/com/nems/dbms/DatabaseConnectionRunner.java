package com.nems.dbms;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;


@Component
public class DatabaseConnectionRunner implements CommandLineRunner  {
	private static final Logger logger = LoggerFactory.getLogger(DatabaseConnectionRunner.class);
	private final JdbcTemplate jdbcTemplate;
	
	public DatabaseConnectionRunner(JdbcTemplate jdbcTemplate) {
	        this.jdbcTemplate = jdbcTemplate;
	}
	 
	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		
		Integer result = jdbcTemplate.queryForObject("select 1", Integer.class);
		if(result !=null && result == 1) {
			logger.info("NEMS MySQL database connection successful");
		}
	}

}
