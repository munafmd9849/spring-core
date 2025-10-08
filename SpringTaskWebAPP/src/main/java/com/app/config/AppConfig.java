package com.app.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;

import com.app.dao.DAO;

@Configuration
@ComponentScan(basePackages= {"com.app.controller","com.app.service"})
@PropertySource("classpath:myDB.properties")
public class AppConfig {
	@Autowired
	private Environment env;
	@Bean
	public DAO obj() {
		DAO d=new DAO();
		d.setUserName(env.getProperty("my.db.userName"));
		d.setUserPass(env.getProperty("my.db.userPass"));
		return d;
	}
}
