package com.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.app.service.Service;
@Component
public class Controller {
	@Autowired
	private Service service;

	@Override
	public String toString() {
		return "Controller [service=" + service + "]";
	}
	
}
