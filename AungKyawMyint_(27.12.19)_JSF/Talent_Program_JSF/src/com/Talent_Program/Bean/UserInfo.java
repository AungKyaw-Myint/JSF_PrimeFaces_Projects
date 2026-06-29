package com.Talent_Program.Bean;

import java.util.ArrayList;
import java.util.List;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

import com.Talent_Program.da.UserData;
import com.Talent_Program.da.UserLogin;
import com.Talent_Program.dao.Login_Register_Dao;
import com.Talent_Program.dao.NonExecuteUpdateQuery;

@ManagedBean
@SessionScoped
public class UserInfo {
	int id;
	String username;
	String password;
	String name;
	String gender;
	byte age;
	String email;
	String country;
	String[] hobby;
	List<UserInfo> list=new ArrayList();
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public byte getAge() {
		return age;
	}
	public void setAge(byte age) {
		this.age = age;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String[] getHobby() {
		return hobby;
	}
	public void setHobby(String[] hobby) {
		this.hobby = hobby;
	}
	public List<UserInfo> getList() {
		return list;
	}
	public void setList(List<UserInfo> list) {
		this.list = list;
	}
	
	public String submit(){
		System.out.println(getUsername());
		System.out.println(getPassword());
		
		UserLogin login=new UserLogin();
		login.setUsername(getUsername());
		login.setPassword(getPassword());
		
		UserData data=new UserData();
		data.setName(getUsername());
		data.setEmail(getEmail());
		data.setAge(getAge());
		data.setGender(getGender());
		data.setCountry(getCountry());
		data.setHobby(getHobby());
		data.setUsername(getUsername());
		
		
		
		Login_Register_Dao query=new Login_Register_Dao();
		query.insertRegister(login, data);
		
		return "login";
	}

	public String login(){
		String pass=getPassword();
		NonExecuteUpdateQuery query=new NonExecuteUpdateQuery();
		UserInfo info=query.selectUser(getUsername());
		this.id=info.getId();
		this.name=info.getName();
		this.email=info.getEmail();
		this.age=info.getAge();
		this.username=info.getName();
		this.country=info.getCountry();
		this.gender=info.getGender();
		
		if(info.name=="" || info.name==null){
			return "register";
		}
		else if(!pass.equals(info.getPassword())){
			return "register";
		}
		else{
			return "home";
		}
		
	}
	
	public String allData(){
		NonExecuteUpdateQuery query=new NonExecuteUpdateQuery();
		list=query.selectAllUser();
		return "profile";
	}
	public String update(String name){
		/*
		UserLogin login=new UserLogin();
		login.setUsername(getUsername());
		login.setPassword(getPassword());
		
		UserData data=new UserData();
		data.setName(getUsername());
		data.setEmail(getEmail());
		data.setAge(getAge());
		data.setGender(getGender());
		data.setCountry(getCountry());
		data.setHobby(getHobby());
		data.setUsername(getUsername());
		
		Login_Register_Dao query=new Login_Register_Dao();
		boolean st=query.updateData(login,data);
		
		*/
		NonExecuteUpdateQuery query=new NonExecuteUpdateQuery();
		UserInfo info=query.selectUser(name);
		this.id=info.getId();
		this.name=info.getName();
		this.email=info.getEmail();
		this.age=info.getAge();
		this.username=info.getName();
		this.country=info.getCountry();
		this.gender=info.getGender();
		
		return "update";
	}
	
	public String updatePost(){
		
		UserLogin login=new UserLogin();
		login.setId(getId());
		login.setUsername(getUsername());
		login.setPassword(getPassword());
		
		UserData data=new UserData();
		data.setId(getId());
		data.setName(getName());
		data.setEmail(getEmail());
		data.setAge(getAge());
		data.setGender(getGender());
		data.setCountry(getCountry());
		data.setHobby(getHobby());
		data.setUsername(getUsername());
		
		Login_Register_Dao query=new Login_Register_Dao();
		boolean st=query.updateData(login,data);
		if(st){
			allData();
		}
		
		return "profile";
	}
	
	public String delete(int id){
		Login_Register_Dao query=new Login_Register_Dao();
		boolean st=query.deleteData(id);
		if(st){
			allData();
		}
		return "profile";
	}
	public String logout(){
		
		return "login";
	}
}
