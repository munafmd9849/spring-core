package com.app.bean;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("std")
public class Student {
	@Value("${my.data.sid}")
	private Integer sid;
	@Value("${my.data.sname}")
	private String sname;
	@Value("${my.data.sage}")
	private Integer sage;
	@Value("${my.data.sAddress:IND}")
	private String sAddress;
	
	
	@Override
	public String toString() {
		return "Student [sid=" + sid + ", sname=" + sname + ", sage=" + sage + ", sAddress=" + sAddress + "]";
	}
	

}
