package com.app.bean;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("service")
public class ExcelService{
	@Value("${my.data.fileName}")
	private String filename;
	@Value("${my.data.mode}")
	private String mode;
	public void setFilename(String filename) {
		this.filename = filename;
	}
	public void setMode(String mode) {
		this.mode = mode;
	}
	
	@PostConstruct
	public void iniitMethod() {
		System.out.println("************Bean life cycle init***********8");
	}
	@PreDestroy
	public void closeLogic() {
		System.out.println("************Bean life cycle destroy***********8");
	}
	
	
	
	@Override
	public String toString() {
		return "ExcelService [filename=" + filename + ", mode=" + mode + "]";
	}
	

}
