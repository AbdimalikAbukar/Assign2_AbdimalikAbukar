package com.va.week2;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class RegisterServlet
 */
@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
	
	private RegisterDao rtDao;
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public RegisterServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		if (rtDao == null) rtDao = new RegisterDao();
		
		String userId = safe(request.getParameter("userId"));
		String password = safe(request.getParameter("password"));
		String repassword = safe(request.getParameter("repassword"));
		String mobile = safe(request.getParameter("mobile"));
		String email = safe(request.getParameter("email"));
		
		boolean hasErrors = false;
		
		 
        if (userId.isEmpty()) {
            request.setAttribute("errUser", "Username cannot be blank.");
            hasErrors = true;
        } else if (userId.length() > 10) {
            request.setAttribute("errUser", "Username must not exceed 10 characters.");
            hasErrors = true;
        }
        
        if (password.isEmpty()) {
            request.setAttribute("errPass", "Password cannot be blank.");
            hasErrors = true;
        } else if (!password.matches("^[0-9$_,]{1,10}$")) {
            request.setAttribute("errPass", "Password max 10 chars and only digits, $, _, comma allowed.");
            hasErrors = true;
        }
        
        if (!mobile.matches("^\\d{10}$")) {
            request.setAttribute("errMobile", "Mobile number must be exactly 10 digits.");
            hasErrors = true;
        }
		
        if (hasErrors) {
            request.removeAttribute("successMsg");
            request.removeAttribute("failMsg");
            request.getRequestDispatcher("RegistrationPage.jsp").forward(request, response);
            return;
        }
        
        RegisterForm rf = new RegisterForm();
		rf.setUser_id(userId);
		rf.setPassword(password);
		rf.setMobile(mobile);
		rf.setEmail(email);

		
		try {int result = rtDao.insertReg(rf);
		
		 if (result == 1) {
             request.setAttribute("successMsg", "Registration Successful!");
             request.getRequestDispatcher("RegistrationPage.jsp").forward(request, response);
             return;
         } else {
             request.setAttribute("failMsg", "Registration Failed.");
             request.getRequestDispatcher("RegistrationPage.jsp").forward(request, response);
             return;
         }
		 
		}  catch (ClassNotFoundException e) {
            e.printStackTrace();
            request.setAttribute("failMsg", "Server error: " + e.getMessage());
            request.getRequestDispatcher("RegistrationPage.jsp").forward(request, response);
            return;
        }
		/*add the database code here.. */
		/* Call the specfic method you wish .. */
		

		
	}
	
    private String safe(String s) {
        return (s == null) ? "" : s.trim();}

}
