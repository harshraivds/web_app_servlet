package com.web_app.model;

import java.sql.*;

public class DBServiceImpl implements DBService {
	private Connection con=null;
	private Statement stmnt = null;
	
	@Override
	public void connectDB() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con= DriverManager.getConnection("jdbc:mysql://localhost:3306/emsdb","root","test");
			stmnt=con.createStatement();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public boolean verifyLogin(String email, String password) {
		try {
			ResultSet result = stmnt.executeQuery("Select * from teacher where email='"+email+"' and password='"+password+"'");
			return result.next();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public ResultSet verifyRegistrationByEmail(String email) {
		try {
			ResultSet result = stmnt.executeQuery("Select * from teacher where email='"+email+"' ");
			return result;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public void createRegistration (String name, String course, String emailId, String mobile, int userId) {
		try {
			int id =0;
			stmnt.executeUpdate("INSERT INTO student (id,name, course, email, mobile, user_id) VALUES ('"+id+"','"+name+"', '"+course+"', '"+emailId+"', '"+mobile+"', '"+userId+"')");
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public ResultSet fetchUserdetails(int userId) {
		try {
			ResultSet result = stmnt.executeQuery("Select * from student where user_id='"+userId+"' ");
			return result;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public void deleteUserByEmail(int id) {
		try {
			stmnt.executeUpdate("delete from student where id='"+id+"'");
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
	}

	@Override
	public ResultSet fetchUserdetailsById(int id) {
		try {
			ResultSet result = stmnt.executeQuery("Select * from student where id='"+id+"' ");
			return result;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public void updateRegistration(int id, String name, String course, String email, String mobile) {
		try {
			stmnt.executeUpdate("update student SET name='"+name+"',course='"+course+"',email='"+email+"',mobile='"+mobile+"' where id='"+id+"'");
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

}
