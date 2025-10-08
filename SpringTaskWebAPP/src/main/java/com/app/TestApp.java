package com.app;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.app.config.AppConfig;
import com.app.controller.Controller;

public class TestApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AnnotationConfigApplicationContext container  =new AnnotationConfigApplicationContext(AppConfig.class);
		
		Controller service=container.getBean(Controller.class);
		
		System.out.println(service);
		
		container.close();

	}

}
