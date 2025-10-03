package com.app;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.app.bean.Student;
import com.app.config.MyAppConfig;

public class TestApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// 1.start the cont
		AnnotationConfigApplicationContext container=new AnnotationConfigApplicationContext(MyAppConfig.class);
		
		// 2 get bean
		
		Student std=container.getBean("std",Student.class);
		
		//Student std2=(Student)container.getBean("std");
		
		// 3 use bean
		
		System.out.println(std);
		
		// close container
		
		container.close();

	}

}
