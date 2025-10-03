package com.app.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.app.repo.iStudent;

@Component("service")
public class StudentService {
	
	@Autowired(required=false)
	@Qualifier("std2")
	public iStudent repo;

	@Override
	public String toString() {
		return "StudentService [repo=" + repo + "]";
	}
	
	
	

}

