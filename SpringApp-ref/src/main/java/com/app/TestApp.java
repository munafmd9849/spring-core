package com.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.app.bean.*;

public class TestApp {

	public static void main(String[] args) {
	
		ApplicationContext container=new ClassPathXmlApplicationContext("applicationContext.xml");
		OrderService service=container.getBean(OrderService.class);
		
		service.order();
	
		((AbstractApplicationContext)container).close();
		
		

	}

}
