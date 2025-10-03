package com.app.bean;

public class Student {
	private Integer sid;
	private String sname;
	private Integer sage;
	
	
	
	
	static {
		System.out.println("student is loaded");
	}
	public Student(){
		System.out.println("Constructure is executed ");
		System.out.println("Student Object is created by SpringF/w...");
		System.out.println(this.toString());
		
	}
	
	
	@Override
	public String toString() {
		return "Student [sid=" + sid + ", sname=" + sname + ", sage=" + sage + "]";
	}
	
	public void setSid(Integer sid) {
		this.sid = sid;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public Integer getSid() {
		return sid;
	}


	public String getSname() {
		return sname;
	}


	public Integer getSage() {
		return sage;
	}


	public void setSage(Integer sage) {
		this.sage = sage;
	}
	
}
