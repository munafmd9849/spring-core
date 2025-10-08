package com.app;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.app.bean.DBConfig;
import com.app.config.AppConfig;

public class TestApp {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext container=new AnnotationConfigApplicationContext(AppConfig.class);
		
		DBConfig db=container.getBean("obj",DBConfig.class);
		
		
		
		
		System.out.println(db);
		
		
		String [] names=container.getBeanDefinitionNames();
		for(String s:names) {
			System.out.println(s);
		}
		System.out.println("*****************************888");
		String msg = container.getBeanDefinition("obj").getResourceDescription();
		System.out.println(msg);
		
		container.close();

	}

}
