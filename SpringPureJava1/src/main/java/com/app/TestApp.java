package com.app;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.app.bean.Token;
import com.app.config.AppConfig;

public class TestApp {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext container=new AnnotationConfigApplicationContext(AppConfig.class);
		
		Token t=container.getBean("obj",Token.class);
		
		//container.getBeanDefinition("obj",Token.class).getres
		
		
		System.out.println(t.getCode());
		
		container.close();

	}

}
