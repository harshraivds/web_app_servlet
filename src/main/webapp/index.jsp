<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>
</head>
<body>
	<h2>login here.......</h2>
	<form action="loginController" method="post">
		username<input type="text" name="email">
		password<input type="password" name="password">
		<input type="submit" value="login">
	</form>
	
	<%
	String msg = (String) request.getAttribute("msg");
    if(msg != null){
        out.println(msg);
    }
	%>
</body>
</html>