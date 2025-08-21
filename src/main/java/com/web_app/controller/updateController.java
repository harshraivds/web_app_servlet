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

@WebServlet("/updateController")
public class updateController extends HttpServlet {
	private static final long serialVersionUID = 1L;
    public updateController() {
        super();
        
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			HttpSession session = request.getSession(false);
			session.setMaxInactiveInterval(10);
			String emailId =(String)session.getAttribute("email");
			DBServiceImpl service = new DBServiceImpl();
			service.connectDB();
			ResultSet resultset =service.verifyRegistrationByEmail(emailId);
			if(resultset.next()) {
				int userId = Integer.parseInt(request.getParameter("id"));
				ResultSet result = service.fetchUserdetailsById(userId);
				int registrationId=0;
				String name =null;
				String course =null;
				String email =null;
				String mobile =null;
				
				if(result.next()) {
					registrationId = result.getInt(1);
					name = result.getString(2);
					course = result.getString(3);
					email = result.getString(4);
					mobile = result.getString(5);
				}
				request.setAttribute("id", registrationId);
				request.setAttribute("name", name);
				request.setAttribute("course", course);
				request.setAttribute("email", email);
				request.setAttribute("mobile", mobile);
				RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/views/update.jsp");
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
			String emailId =(String)session.getAttribute("email");
			DBServiceImpl service = new DBServiceImpl();
			service.connectDB();
			ResultSet resultset =service.verifyRegistrationByEmail(emailId);
			int userId=0;
			if(resultset.next()) {
				userId = resultset.getInt(1);
			}
			int id = Integer.parseInt(request.getParameter("id"));
			String name = request.getParameter("name");
			String course = request.getParameter("course");
			String email = request.getParameter("email");
			String mobile = request.getParameter("mobile");
			
			service.updateRegistration(id, name, course, email, mobile);
			ResultSet fetchUserdetails = service.fetchUserdetails(userId);
			request.setAttribute("fetchUserdetails", fetchUserdetails);
			RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/views/list_registration.jsp");
			rd.forward(request, response);
		} catch (Exception e) {
			e.printStackTrace();
		}
	
	}

}
