package com.Talent_Program.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

import com.mysql.jdbc.PreparedStatement;
import com.primefaces.bean.User;

public class NonExecuteUpdateQuery {
	final String secretKey = "abc";
	private static Connection con=null;
	
	private String loginSelectAcc	="select * from student_info where id=?";
	private String loginSelectAcc2	="select * from student_info where email=?";
	private String allData			="select * from student_info";
	
	static{
		con=ConnectionProvider.getConnection();
	}
	public User selectUser(int id){
		User info=new User();
		PreparedStatement ps=null;
		
		try{
			ps=(PreparedStatement) con.prepareStatement(loginSelectAcc);
			ps.setInt(1, id);
			ResultSet rs=ps.executeQuery();
			System.out.println(id);
			while(rs.next()){
				info.setId(rs.getInt("id"));
				info.setName(rs.getString("name"));
				info.setEmail(rs.getString("email"));
				info.setDob1(rs.getString("dob"));
				info.setGender(getGenderName(rs.getString("gender")));
				info.setPh(rs.getString("ph"));
				info.setAddress(rs.getString("address"));
			}
		}catch(SQLException e){
			e.printStackTrace();
		}
		return info;
	}
	public User selectUserName(String email){
		User info=new User();
		PreparedStatement ps=null;
		
		try{
			ps=(PreparedStatement) con.prepareStatement(loginSelectAcc2);
			ps.setString(1, email);
			ResultSet rs=ps.executeQuery();
			while(rs.next()){
				info.setId(rs.getInt("id"));
				info.setName(rs.getString("name"));
				info.setEmail(rs.getString("email"));
				info.setDob1(rs.getString("dob"));
				info.setGender(getGenderName(rs.getString("gender")));
				info.setPh(rs.getString("ph"));
				info.setAddress(rs.getString("address"));
			}
		}catch(SQLException e){
			e.printStackTrace();
		}
		return info;
	}
	public List<User> selectAllUser(){
		
		List<User> lists=new ArrayList();
		PreparedStatement ps=null;
		
		try{
			ps=(PreparedStatement) con.prepareStatement(allData);
			ResultSet rs=ps.executeQuery();
			
			while(rs.next()){
				
				String hob = rs.getString("hobby");
				String[] hobby = new String[hob.length()];
				int count=0;

				for (int i = 0; i < hob.length(); i++) {
					char a=hob.charAt(i);
					System.out.println(count+" |"+rs.getString("hobby"));
					switch(a){
						case '1':if(hob.length()-1==i)
									hobby[count]="Reading";
								else
									hobby[count]="Reading,";
								count++;
							break;
							
						case '2':if(hob.length()-1==i)
									hobby[count]="Sport";
								else
									hobby[count]="Sport,";
								count++;
							break;
						case '3':if(hob.length()-1==i)
									hobby[count]="Music";
								else
									hobby[count]="Music,";
								count++;
							break;
							
						case '4':if(hob.length()-1==i)
									hobby[count]="Travelling";
								else
									hobby[count]="Travelling,";
								count++;
							break;
							
						case '5':if(hob.length()-1==i)
									hobby[count]="Null";
								count++;
							break;
							
						default:
					}
				}
				
				User info=new User();
				info.setId(rs.getInt("id"));
				info.setName(rs.getString("name"));
				info.setEmail(rs.getString("email"));
				info.setDob1(rs.getString("dob"));
				info.setGender(getGenderName(rs.getString("gender")));
				info.setPh(rs.getString("ph"));
				info.setAddress(rs.getString("address"));
				info.setHobby(hobby);
				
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
