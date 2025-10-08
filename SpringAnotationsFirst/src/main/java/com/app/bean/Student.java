package com.app.bean;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
@Component("std")

public class Student {

	@Value("10")
	private Integer sid;
	
	@Value("Sachin")

	private String sname;
	
	@Value("55")
	private Integer sage;

	@Override
	public String toString() {
		return "Student [sid=" + sid + ", sname=" + sname + ", sage=" + sage + "]";
	}
	

}
