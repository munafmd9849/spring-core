package com.app;


import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.app.bean.ExcelService;
import com.app.config.ApplicationContextConfig;

public class TestApp {

	public static void main(String[] args) throws Exception {
		
		AnnotationConfigApplicationContext container=new AnnotationConfigApplicationContext(ApplicationContextConfig.class);
		
		ExcelService service=container.getBean("service", ExcelService.class);
		
		System.out.println(service);
		
		Thread.sleep(5000);
		
		container.close();
		


	}

}
