package com.Talent_Program.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.Talent_Program.Bean.UserInfo;
import com.Talent_Program.da.UserData;
import com.Talent_Program.da.UserLogin;

public class Login_Register_Dao {
	final String secretKey = "abc";
	private static Connection con=null;
	
	private String insertRegisterLogin="insert into user_login(id, user_name, user_pass) values(?,?,?)";
	private String insertRegisterData="insert into user_data (id, name, gender, age, email, country, hobby, user_name) values(?,?,?,?,?,?,?,?)";
	private String updateRegisterLogin="update user_login set user_name=?,user_pass=? where id=?";
	private String updateRegisterData="update user_data set name=?,gender=?,age=?,email=?,country=?,hobby=?,user_name=? where id=?";
	private String deleteRegisterLogin="delete from user_login where id=?";
	private String deleteRegisterdata="delete from user_data where id=?";
	
	static{
		con=ConnectionProvider.getConnection();
	}
	
	public boolean insertRegister(UserLogin login, UserData data){
		
		try{
			PreparedStatement ps=con.prepareStatement(insertRegisterLogin);
			
			ps.setInt(1, 0);
			ps.setString(2, login.getUsername());
			ps.setString(3, login.getPassword());
			ps.executeUpdate();
			
			ps=con.prepareStatement(insertRegisterData);
			
			ps.setInt(1, 0);
			ps.setString(2, data.getName());
			ps.setString(3, data.getGender());
			ps.setInt(4, data.getAge());
			ps.setString(5, data.getEmail());
			String a="";
			for(int i = 0; i < data.getHobby().length; i++){

				   a+=(data.getHobby()[i].toString());

			}
			ps.setString(6, data.getCountry());
			ps.setString(7, a);
			ps.setString(8, data.getUsername());
			ps.executeUpdate();
			
			
		}catch(SQLException e){
			return false;
		}
		return true;
	}
	
	public boolean updateData(UserLogin login, UserData data){
		
		try{
			PreparedStatement ps=con.prepareStatement(updateRegisterLogin);
			
			ps.setString(1, login.getUsername());
			ps.setString(2, login.getPassword());
			ps.setInt(3, login.getId());
			ps.executeUpdate();
			
			ps=con.prepareStatement(updateRegisterData);
			
			ps.setString(1, data.getName());
			ps.setString(2, data.getGender());
			ps.setInt(3, data.getAge());
			ps.setString(4, data.getEmail());
			String a="";
			for(int i = 0; i < data.getHobby().length; i++){

				   a+=(data.getHobby()[i].toString());

			}
			ps.setString(5, data.getCountry());
			ps.setString(6, a);
			ps.setString(7, data.getUsername());
			ps.setInt(8, login.getId());
			ps.executeUpdate();
			
		}catch(SQLException e){
			return false;
		}
		return true;
	}
	
	public boolean deleteData(int id){
		
		try{
			PreparedStatement ps=con.prepareStatement(deleteRegisterLogin);
			
			ps.setInt(1, id);
			ps.executeUpdate();
			
			ps=con.prepareStatement(deleteRegisterdata);
			
			ps.setInt(1, id);
			ps.executeUpdate();
			
		}catch(SQLException e){
			return false;
		}
		return true;
	}
}
