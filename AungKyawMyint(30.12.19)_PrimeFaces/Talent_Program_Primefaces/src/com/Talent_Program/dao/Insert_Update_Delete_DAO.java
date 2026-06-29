package com.Talent_Program.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

import com.primefaces.bean.User;
import com.primefaces.bean.UserInfo;

public class Insert_Update_Delete_DAO {
	final String secretKey = "abc";
	private static Connection con=null;
	
	private String insert="insert into student_info(id, name, email,pass,dob,gender,ph,address,hobby) values(?,?,?,?,?,?,?,?,?)";
	private String update="update student_info set name=?,email=?,pass=?,dob,gender=?,ph=?,address=?,hobby=? where id=?";
	private String delete="delete from student_info where id=?";
	
	static{
		con=ConnectionProvider.getConnection();
	}
	
	public boolean insertRegister(User user){
		
		try{
			PreparedStatement ps=con.prepareStatement(insert);
			String a="";
			for(int i = 0; i < user.getHobby().length; i++){

				   a+=(user.getHobby()[i].toString());

			}
			SimpleDateFormat format1 = new SimpleDateFormat("dd-MM-yyyy");
			String formatted = format1.format(user.getDob()).toString();
			
			ps.setInt(1, 0);
			System.out.println("1");
			ps.setString(2, user.getName());System.out.println("2");
			ps.setString(3, user.getEmail());System.out.println("3");
			ps.setString(4, user.getPass());System.out.println("4");
			ps.setString(5, formatted);System.out.println("5");
			ps.setString(6, user.getGender());System.out.println("6");
			ps.setString(7, user.getPh());System.out.println("7");
			ps.setString(8, user.getAddress());System.out.println("8");
			ps.setString(9, a);System.out.println("9");
			ps.executeUpdate();System.out.println("10");
			
		}catch(SQLException e){
			System.out.println("Fail Query |");
			return false;
		}
		System.out.println("Success SQL Query return|");
		return true;
	}
	
	public boolean updateData(User user){
		
		try{
			PreparedStatement ps=con.prepareStatement(update);
			
			String a="";
			for(int i = 0; i < user.getHobby().length; i++){

				   a+=(user.getHobby()[i].toString());

			}
			SimpleDateFormat format1 = new SimpleDateFormat("dd-MM-yyyy");
			String formatted = format1.format(user.getDob()).toString();
			
			System.out.println("1");
			ps.setString(1, user.getName());System.out.println("2");
			ps.setString(2, user.getEmail());System.out.println("3");
			ps.setString(3, user.getPass());System.out.println("4");
			ps.setString(4, formatted);System.out.println("5");
			ps.setString(5, user.getGender());System.out.println("6");
			ps.setString(6, user.getPh());System.out.println("7");
			ps.setString(7, user.getAddress());System.out.println("8");
			ps.setString(8, a);System.out.println("9");
			ps.setInt(9, user.getId());System.out.println("9");
			ps.executeUpdate();System.out.println("10");
			
		}catch(SQLException e){
			return false;
		}
		return true;
	}
	
	public boolean deleteData(int id){
		
		try{
			PreparedStatement ps=con.prepareStatement(delete);
			
			ps.setInt(1, id);
			ps.executeUpdate();
			
			
		}catch(SQLException e){
			System.out.println("Delete Fail!");
			return false;
		}
		System.out.println("Delete Success!");
		return true;
	}
}
