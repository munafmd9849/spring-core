package com.app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.app.bean.Token;

@Configuration
public class AppConfig {
	@Bean
	public Token obj() {
		Token t=new Token();
		t.setCode(400);
		return t;
	}
}
