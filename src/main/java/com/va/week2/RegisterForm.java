package com.va.week2;
/*
 * Model --/ Entity class is here...
 */

public class RegisterForm {
	
private String user_id;
public String getUser_id() {
	return user_id;
}
public void setUser_id(String user_id) {
	this.user_id = user_id;
}
public String getPassword() {
	return password;
}
public void setPassword(String password) {
	this.password = password;
}
private String password;
//...do for others as shown... 

private String mobile;

public String getMobile() {
	return mobile;
}

public void setMobile(String mobile) {
	this.mobile = mobile;
}

private String repassword;

public String getRepassword(){
	return repassword;
}

public void setRepassword(String repassword) {
	this.repassword = repassword;
}

private String email;

public String getEmail() {
	return email;
	
}

public void setEmail(String email) {
	this.email = email;
}
	




}
