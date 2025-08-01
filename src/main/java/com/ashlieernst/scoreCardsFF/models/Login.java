package com.ashlieernst.scoreCardsFF.models;

import jakarta.validation.constraints.Email;


public class Login {
	
	
	@Email(message="Please enter a valid email")
	private String email;
	    
	
	private String password;
	  
	public Login() {}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
	

}
