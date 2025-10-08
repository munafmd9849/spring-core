package com.app;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.app.bean.Student;
import com.app.config.MyAppConfig;

public class TestApp {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext container=new AnnotationConfigApplicationContext(MyAppConfig.class);
//		container.scan("com.app");
//		container.refresh();
		
		Student std=container.getBean("std",Student.class);
		System.out.println(std);
		
		String msg = container.getBeanDefinition("std").getResourceDescription();
		System.out.println(msg);
		
		container.close();
	}

}
