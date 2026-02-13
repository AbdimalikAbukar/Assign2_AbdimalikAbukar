<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%
    String userId = request.getAttribute("userId") != null ? (String)request.getAttribute("userId") : "";
    String mobile = request.getAttribute("mobile") != null ? (String)request.getAttribute("mobile") : "";
    String email  = request.getAttribute("email")  != null ? (String)request.getAttribute("email")  : "";
    String errUser   = request.getAttribute("errUser") != null ? (String)request.getAttribute("errUser") : "";
    String errPass   = request.getAttribute("errPass") != null ? (String)request.getAttribute("errPass") : "";
    String errMobile = request.getAttribute("errMobile") != null ? (String)request.getAttribute("errMobile") : "";

    String successMsg = request.getAttribute("successMsg") != null ? (String)request.getAttribute("successMsg") : "";
    String failMsg    = request.getAttribute("failMsg") != null ? (String)request.getAttribute("failMsg") : "";
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Student Register Page</title>


 <link rel="stylesheet" href="css/style.css" />

<script>
function validateForm() {
    const userId   = document.getElementById("userId").value.trim();
    const pass     = document.getElementById("password").value.trim();
    const repass   = document.getElementById("repassword").value.trim();
    const mobile   = document.getElementById("mobile").value.trim();
    const email    = document.getElementById("email").value.trim();


    //get rid of errors
    document.getElementById("uErr").innerText = "";
    document.getElementById("pErr").innerText = "";
    document.getElementById("mErr").innerText = "";
    document.getElementById("pErr").innerText = "";
    document.getElementById("mErr").innerText = "";

    let ok = true;

    //username validation
    if (userId.length === 0) {
        document.getElementById("uErr").innerText = "Username cannot be blank.";
        ok = false;
    } else if (userId.length > 10) {
        document.getElementById("uErr").innerText = "Username must not exceed 10 characters.";
        ok = false;
    }

    //password validation
    const passRegex = /^[0-9$_,]{1,10}$/;
    if (pass.length === 0) { 
        document.getElementById("pErr").innerText = "Password cannot be blank.";
        ok = false;
    } else if (!passRegex.test(pass)) {
        document.getElementById("pErr").innerText =
            "Only digits, $, _, comma allowed, 10 Char max.";
        ok = false;
    }
    
    //pass re-entry
    if (repass.length === 0) {
        document.getElementById("rpErr").innerText = "Enter correct password";
        ok = false;
    } else if (repass !== pass) {
        document.getElementById("rpErr").innerText = "Enter correct password";
        ok = false;
    }

    //mobile validation
    const mobRegex = /^\d{10}$/;
    if (!mobRegex.test(mobile)) {
        document.getElementById("mErr").innerText = "Mobile must be exactly 10 digits.";
        ok = false;
    }
    
    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    if (email.length === 0) {
        document.getElementById("eErr").innerText = "Email Field can not be Blank";
        ok = false;
    } else if (!emailRegex.test(email)) {
        document.getElementById("eErr").innerText = "Enter valid Email Id";
        ok = false;
    }

    return ok;
}
</script>
</head>

<body>
<div align="center" class="outerBox">

  
    <img src="images/banner.png" alt="Banner" class="banner" />

    <h1>Student Register Page</h1>

   
    <% if(!successMsg.isEmpty()) { %>
        <div class="success"><%= successMsg %></div>
    <% } %>

    <% if(!failMsg.isEmpty()) { %>
        <div class="fail"><%= failMsg %></div>
    <% } %>

    <form action="<%=request.getContextPath()%>/RegisterServlet" method="post"
          onsubmit="return validateForm();">

        <table class="formTable">
            <tr>
                <td>Username</td>
                <td>
                    <input type="text" id="userId" name="userId" value="<%= userId %>" />
                    <div class="err" id="uErr"><%= errUser %></div>
                </td>
            </tr>

            <tr>
                <td>Password</td>
                <td>
                    <input type="password" id="password" name="password" />
                    <div class="err" id="pErr"><%= errPass %></div>
                </td>
            </tr>
            
            <tr>
                <td class="label">Re-Type Password</td>
                <td class="field">
                    <input type="password" id="repassword" name="repassword">
                </td>
                <td class="errCell">
                    <span class="err" id="rpErr"></span>
                </td>
            </tr>

            <tr>
                <td>Mobile Number</td>
                <td>
                    <input type="text" id="mobile" name="mobile" value="<%= mobile %>" />
                    <div class="err" id="mErr"><%= errMobile %></div>
                </td>
            </tr>
            
             <tr>
                <td class="label">Email Id</td>
                <td class="field">
                    <input type="text" id="email" name="email" value="<%= email %>">
                </td>
                <td class="errCell">
                    <span class="err" id="eErr"></span>
                </td>
            </tr>
            
             <tr>
                <td class="label"></td>
                <td class="field">
                    <div class="captchaBox">
                        <img src="images/captcha.png" alt="captcha" class="captchaImg"
                             onerror="this.style.display='none'; this.parentElement.innerHTML='(captcha image here)';">
                    </div>
                </td>
                <td class="errCell">
                    <span class="err">*</span>
                </td>
            </tr>
            
             <tr>
                <td class="label">Enter Captcha Image</td>
                <td class="field">
                    <input type="text" id="captcha" name="captcha">
                </td>
                <td class="errCell">
                    <span class="err">*Enter valid captcha</span>
                </td>
            </tr>
            
             <tr>
                <td></td>
                <td class="btnRow">
                    <button type="submit" class="submitBtn">Submit</button>
                </td>
                <td></td>
            </tr>
            
        </table>

        <br/>
        <input type="submit" value="Submit" />
        <input type="reset" value="Clear" />
    </form>
</div>
</body>
</html>
