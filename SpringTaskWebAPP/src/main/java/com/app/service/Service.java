package com.app.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.app.dao.DAO;
@Component
public class Service {
	

	@Autowired
	private DAO doa;

	public DAO getDoa() {
		return doa;
	}

	@Override
	public String toString() {
		return "Service [doa=" + doa + "]";
	}
	
	
}
