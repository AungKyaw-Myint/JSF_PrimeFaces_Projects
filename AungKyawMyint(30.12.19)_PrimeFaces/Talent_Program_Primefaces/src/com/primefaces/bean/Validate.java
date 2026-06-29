package com.primefaces.bean;

public class Validate {
	
	public String checkName(String name) {
		// TODO Auto-generated method stub
		if(name.length()<=4){
			return "Your Name is too weak";
		}else{
			return "Strong";
		}
	}
}
