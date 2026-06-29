package com.primefaces.Controller;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

import com.Talent_Program.dao.Insert_Update_Delete_DAO;
import com.primefaces.bean.User;


@ManagedBean
@SessionScoped
public class InsertController {
	
	public String submit(){
		
		Insert_Update_Delete_DAO query=new Insert_Update_Delete_DAO();
		//query.insertRegister(User.obj());
		//System.out.println("User Obj Data"+user.obj());
		return "register";
	}

}
