package com.Talent_Program.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

import com.Talent_Program.Bean.UserInfo;
import com.mysql.jdbc.PreparedStatement;

public class NonExecuteUpdateQuery {
	final String secretKey = "abc";
	private static Connection con=null;
	
	private String loginSelectAcc	="select * from user_login lo,user_data da where lo.user_name=da.user_name and lo.user_name=?";
	private String allData			="select * from user_login lo,user_data da where lo.user_name=da.user_name";
	
	static{
		con=ConnectionProvider.getConnection();
	}
	public UserInfo selectUser(String username){
		UserInfo info=new UserInfo();
		PreparedStatement ps=null;
		
		try{
			ps=(PreparedStatement) con.prepareStatement(loginSelectAcc);
			ps.setString(1, username);
			ResultSet rs=ps.executeQuery();
			System.out.println(username);
			while(rs.next()){
				info.setId(rs.getInt("id"));
				info.setUsername(rs.getString("user_name"));
				info.setPassword(rs.getString("user_pass"));
				info.setName(rs.getString("name"));
				info.setGender(getGenderName(rs.getString("gender")));
				info.setAge(rs.getByte("age"));
				info.setEmail(rs.getString("email"));
				info.setCountry(rs.getString("country"));
				//info.setHobby(rs.getString("hobby"));
			}
		}catch(SQLException e){
			e.printStackTrace();
		}
		return info;
	}
	public List<UserInfo> selectAllUser(){
		
		List<UserInfo> lists=new ArrayList();
		PreparedStatement ps=null;
		
		try{
			ps=(PreparedStatement) con.prepareStatement(allData);
			ResultSet rs=ps.executeQuery();
			System.out.println("change________________");
			while(rs.next()){
				
				UserInfo info=new UserInfo();
				info.setId(rs.getInt("id"));
				info.setUsername(rs.getString("user_name"));
				info.setPassword(rs.getString("user_pass"));
				info.setName(rs.getString("name"));
				info.setGender(getGenderName(rs.getString("gender")));
				info.setAge(rs.getByte("age"));
				info.setEmail(rs.getString("email"));
				info.setCountry(rs.getString("country"));
				//info.setHobby(rs.getString("hobby"));
				
				lists.add(info);
			}
		}catch(SQLException e){
			e.printStackTrace();
		}
		return lists;
	}

	public String getGenderName(String gender){  
		if(gender.equals("M")){  
			return "Male";  
		}else return "Female";  
	}  

}
