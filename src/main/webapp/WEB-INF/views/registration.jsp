<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ include file="menu.jsp" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register here</title>
</head>
<body>
	<h2>Register here......</h2>
		<form action="registrationCon" method="post">
	<pre>
		name<input type="text" name="name">
		course<input type="text" name="course">
		email<input type="text" name="email">
		mobile<input type="text" name="mobile">
		<input type="submit" value="submit">
	</pre>
	</form>
	<%
	String msg = (String) request.getAttribute("msg");
    if(msg != null){
        out.println(msg);
    }
	%>
</body>
</html>