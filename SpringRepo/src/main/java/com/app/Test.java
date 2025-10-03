package com.app;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.app.config.ApplicationContextConfig;
import com.app.services.StudentService;

public class Test {

	public static void main(String[] args) throws InterruptedException {
		AnnotationConfigApplicationContext container=new AnnotationConfigApplicationContext(ApplicationContextConfig.class);
		
		StudentService service=container.getBean("service",StudentService.class);
		
		System.out.println(service);
		
		Thread.sleep(3000);
		
		container.close();
		
		
		
		
		

	}

}
