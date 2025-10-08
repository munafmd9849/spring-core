package com.app.dao;

public class DAO {
	
	public void setUserName(String userName) {
		this.userName = userName;
	}

	public void setUserPass(String userPass) {
		this.userPass = userPass;
	}

	private String userName;
	
	
	private String userPass;

	public String getUserName() {
		return userName;
	}

	public String getUserPass() {
		return userPass;
	}

	@Override
	public String toString() {
		return "DOA [userName=" + userName + ", userPass=" + userPass + "]";
	}
	

	
}
