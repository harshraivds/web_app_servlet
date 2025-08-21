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

@WebServlet("/registrationCon")
public class registrationController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	public registrationController() {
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
//			int userId=0;
			if(result.next()) {
//				int userId = result.getInt(1);
				RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/views/registration.jsp");
				rd.forward(request, response);
			}else {
				request.setAttribute("msg", "Login first to access this resourse");
				RequestDispatcher rd = request.getRequestDispatcher("index.jsp");
				rd.forward(request, response);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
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
				String name = request.getParameter("name");
				String course = request.getParameter("course");
				String emailId = request.getParameter("email");
				String mobile = request.getParameter("mobile");
				service.createRegistration( name, course, emailId, mobile, userId);
				request.setAttribute("msg", "Register Successfully");
				RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/views/registration.jsp");
				rd.forward(request, response);
			}else {
				request.setAttribute("msg", "Login first to access this resourse");
				RequestDispatcher rd = request.getRequestDispatcher("index.jsp");
				rd.forward(request, response);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
