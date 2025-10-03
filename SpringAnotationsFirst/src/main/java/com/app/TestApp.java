package com.app;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.app.bean.Student;
import com.app.config.MyAppConfig;

public class TestApp {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext container=new AnnotationConfigApplicationContext(MyAppConfig.class);
//		container.scan("com.app");
//		container.refresh();
		Student std=container.getBean(Student.class);
		System.out.println(std);
		container.close();
	}

}
