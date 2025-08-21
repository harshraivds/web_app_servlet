package com.web_app.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.ResultSet;

import com.web_app.model.DBServiceImpl;

@WebServlet("/listRegistration")
public class list_registrationController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public list_registrationController() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			HttpSession session = request.getSession(false);
			session.setMaxInactiveInterval(10);
			String email=(String)session.getAttribute("email");
			
			DBServiceImpl service = new DBServiceImpl();
			service.connectDB();
			ResultSet result = service.verifyRegistrationByEmail(email);
			int userId=0;
			if(result.next()) {
				userId = result.getInt(1);
				ResultSet fetchUserdetails = service.fetchUserdetails(userId);
				request.setAttribute("fetchUserdetails", fetchUserdetails);
				RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/views/list_registration.jsp");
				rd.forward(request, response);
			}else {
			request.setAttribute("fetchUserdetails", "Login to access this resourse");
			RequestDispatcher rd = request.getRequestDispatcher("index.jsp");
			rd.forward(request, response);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}

}
