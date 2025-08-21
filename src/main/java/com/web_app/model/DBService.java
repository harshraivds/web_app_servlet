package com.web_app.model;

import java.sql.ResultSet;

public interface DBService {
	public void connectDB();
	public boolean verifyLogin(String email, String password);
	public ResultSet verifyRegistrationByEmail(String email);
	public void createRegistration(String name,String course,String emailId, String mobile, int userId);
	public ResultSet fetchUserdetails(int userId);
	public void deleteUserByEmail(int id);
	public ResultSet  fetchUserdetailsById(int id);
	public void updateRegistration(int id, String name, String course, String email, String mobile);
}

