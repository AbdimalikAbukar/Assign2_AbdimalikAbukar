package com.va.week2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class RegisterDao {
	
	private static final String url = 
			"jdbc:mysql://localhost:3306/cpan368?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
	private static final String USER = "abdimalik_cpan368";
	private static final String PASS = "class123";
	
	private Connection getConnection() throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		return DriverManager.getConnection(url, USER, PASS);
	} 
	/*
	 * Write the methods for CRUD operation..
	 */
	
	public int insertReg(RegisterForm registerForm) throws ClassNotFoundException {
		
		//... add the code here. 
		if (registerForm == null) return 0;
		String username = safe(registerForm.getUser_id());
		String password = safe(registerForm.getPassword());
		String mobile = safe(registerForm.getMobile());
		String email = safe(registerForm.getEmail());
		
		if (username.isEmpty() || username.length() > 10) return 0;
		if (password.isEmpty() || !password.matches("^[0-9$_,]{1,10}$")) return 0;
		if (!mobile.matches("^\\d{10}$")) return 0;
		if (email.isEmpty() || !email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) return 0;
		String sql = "INSERT INTO student_registration (username, password, mobile, email) VALUES (?, ?, ?, ?)";
		
		try (Connection con = getConnection();
				PreparedStatement ps = con.prepareStatement(sql)){
			ps.setString(1, username);
			ps.setString(2, password);
			ps.setString(3, mobile);
			ps.setString(4, email);
			return ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
			return 0;
		}
		
		
	}
	
	public boolean selectByUsername(String username) throws ClassNotFoundException{
		String u = safe(username);
		if (u.isEmpty()) 
			return false;
		
		String sql = "SELECT 1 FROM student_registration WHERE username = ? LIMIT 1";
		try (Connection con = getConnection();
				PreparedStatement ps = con.prepareStatement(sql)){
			ps.setString(1, u);
			try(ResultSet rs = ps.executeQuery()){
				return rs.next();
			}
			
		}catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
		
	}
	
	private String safe(String s) {
		if (s == null)
			return "";
		else
			return s.trim();
	}
	}

	

