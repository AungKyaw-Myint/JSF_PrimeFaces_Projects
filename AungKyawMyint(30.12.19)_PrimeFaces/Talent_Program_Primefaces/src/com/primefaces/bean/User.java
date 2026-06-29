package com.primefaces.bean;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

import com.Talent_Program.dao.Insert_Update_Delete_DAO;
import com.Talent_Program.dao.NonExecuteUpdateQuery;

@ManagedBean
@SessionScoped
public class User {
	private int id;
	private String name;
	private String email;
	private String pass;
	private Date dob;
	private String dob1;
	private String gender;
	private String ph;
	private String address;
	private String[] hobby;
	private String hob;
	List<User> list=new ArrayList();
	
	public User(){
		this.name="";
		this.email="";
		this.gender="";
		this.ph="";
		this.address="";
		this.hobby=null;
	}
	
	public UserInfo obj(){
		
		UserInfo info=new UserInfo();
		info.setId(getId());
		info.setName(getName());
		info.setEmail(getEmail());
		info.setPass(getPass());
		//info.setDob("");
		info.setGender(getGender());
		info.setPh(getPh());
		info.setAddress(getAddress());
		info.setHobby(getHobby());
		
		return info;
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPass() {
		return pass;
	}
	public void setPass(String pass) {
		this.pass = pass;
	}
	public Date getDob() {
		return dob;
	}

	public void setDob(Date dob) {
		this.dob = dob;
	}
	public String getDob1() {
		return dob1;
	}

	public void setDob1(String dob1) {
		this.dob1 = dob1;
	}
	public String getHob() {
		return hob;
	}

	public void setHob(String hob) {
		this.hob = hob;
	}

	/*public String getDob1() {
		return dob1;
	}

	public void setDob1(String dob1) {
		//2003-06-24
		String dateFormat="";
		String mystring = new String(dob1);
		dateFormat=mystring.substring(-2)+"-" +mystring.substring(6,8)+"-"+mystring.substring(1,4);
		System.out.println(mystring.substring(-2)+"-" +mystring.substring(6,8)+"-"+mystring.substring(1,4));
		
		this.dob1 = dob1;
	}
*/
	/*
	public String getDob() {
		return dob;
	}
	public void setDob(String dob) {
		System.out.println("input date |"+dob);
		SimpleDateFormat format1 = new SimpleDateFormat("yyyy-MM-dd");
		String formatted = format1.format(dob).toString();
		System.out.println("input date |"+formatted);
		this.dob = dob;
	}
*/
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getPh() {
		return ph;
	}
	public void setPh(String ph) {
		this.ph = ph;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String[] getHobby() {
		return hobby;
	}
	public void setHobby(String[] hobby) {
		this.hobby = hobby;
	}
	public List<User> getList() {
		return list;
	}

	public void setList(List<User> list) {
		this.list = list;
	}
/*
	public String submit(){
		
		System.out.println("Save |" +obj().getName());
		
		Insert_Update_Delete_DAO query=new Insert_Update_Delete_DAO();
		query.insertRegister(this);
		System.out.println("Success Query in Controller |");
		return "registerTest";
	}
	
	public String allData(){
		NonExecuteUpdateQuery query=new NonExecuteUpdateQuery();
		list=query.selectAllUser();
		return "registerTest";
	}
	public String delete(int id){
		System.out.println("ID No |"+id);
		Insert_Update_Delete_DAO query=new Insert_Update_Delete_DAO();
		boolean st=query.deleteData(id);
		if(st){
			allData();
		}
		return "profile";
	}
	public String update(int id){
		
		System.out.println("Update |" +obj().getName());
		
		Insert_Update_Delete_DAO query=new Insert_Update_Delete_DAO();
		query.updateData(this);
		System.out.println("Success Query in Controller |");
		return "registerTest";
	}*/
	
	public String submit(){
		
		System.out.println("Save |" +obj().getName());
		
		Insert_Update_Delete_DAO query=new Insert_Update_Delete_DAO();
		query.insertRegister(this);
		System.out.println("Success Query in Controller |");
		allData();
		return "registerTest";
	}
	
	public String allData(){
		NonExecuteUpdateQuery query=new NonExecuteUpdateQuery();
		list=query.selectAllUser();
		return "registerTest";
	}
	public String delete(int id){
		System.out.println("ID No |"+id);
		Insert_Update_Delete_DAO query=new Insert_Update_Delete_DAO();
		boolean st=query.deleteData(id);
		if(st){
			allData();
		}
		return "registerTest";
	}
	public String update(int id){
		
		System.out.println("Update |" +id);
		NonExecuteUpdateQuery query=new NonExecuteUpdateQuery();
		User info=query.selectUser(id);
		
		this.id=info.getId();
		this.name=info.getName();
		this.email=info.getEmail();
		this.dob=info.getDob();
		this.gender=info.getGender();
		this.ph=info.getPh();
		this.address=info.getAddress();
		
		return "update";
	}
	public String saveUpdate(){
		Insert_Update_Delete_DAO query=new Insert_Update_Delete_DAO();
		boolean st=query.updateData(this);
		if(st){
			allData();
		}
		return "registerTest";
	}
	public String login(){
		String pass=getPass();
		NonExecuteUpdateQuery query=new NonExecuteUpdateQuery();
		User info=query.selectUserName(getEmail());
		this.id=info.getId();
		this.name=info.getName();
		this.email=info.getEmail();
		this.dob=info.getDob();
		this.gender=info.getGender();
		this.ph=info.getPh();
		this.address=info.getAddress();
		
		if(info.name=="" || info.name==null){
			return "register";
		}
		else if(!pass.equals(info.getPass())){
			return "register";
		}
		else{
			return "profile";
		}
		
	}
}
