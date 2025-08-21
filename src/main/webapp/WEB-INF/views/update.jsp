<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>update page</title>
</head>
<body>
	<h2>Update here</h2>
	<form action="" method="post">
	<pre>
		<input type="hidden" name="id" value="<%=request.getAttribute("id")%>">
		name<input type="text" name="name" value="<%=request.getAttribute("name")%>">
		course<input type="text" name="course" value="<%=request.getAttribute("course")%>">
		email<input type="text" name="email" value="<%=request.getAttribute("email")%>">
		mobile<input type="text" name="mobile" value="<%=request.getAttribute("mobile")%>">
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