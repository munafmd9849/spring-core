package com.app.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;

import com.app.bean.DBConfig;

@Configuration
@PropertySource("classpath:myDb.properties")
public class AppConfig {
	
	@Autowired
	private Environment env;
	
	@Bean
	public DBConfig obj() {
		DBConfig db=new DBConfig();
		db.setUserName(env.getProperty("my.Db.userName"));
		db.setUserPass(env.getProperty("my.Db.userPass"));
		return db;
	}

}
