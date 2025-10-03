package com.app.bean;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("service")
public class ExcelService implements InitializingBean,DisposableBean{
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
	private void iniitMethod() {
		System.out.println("the connection is established");
	}
	private void closeLogic() {
		System.out.println("the connection is closed");
	}
	
	public void destroy() {
		closeLogic();
	}
	public void afterPropertiesSet() {
		iniitMethod();
	}
	
	@Override
	public String toString() {
		return "ExcelService [filename=" + filename + ", mode=" + mode + "]";
	}
	

}
