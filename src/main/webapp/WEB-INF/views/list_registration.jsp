<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page import="java.sql.ResultSet"%>
<%@ include file="menu.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<table>
		<tr>
			<th>
				Id
			</th>
			<th>
				Name
			</th>
			<th>
				Course
			</th>
			<th>
				Email
			</th>
			<th>
				Mobile
			</th>
			<th>
				update
			</th>
			<th>
				delete
			</th>
		</tr>
		
		<%
		ResultSet result =(ResultSet)request.getAttribute("fetchUserdetails");
		while(result.next()){%>
		<tr>
		<td>
			<%=result.getInt(1)%>
		</td>
		<td>
			<%=result.getString(2)%>
		</td>
		<td>
			<%=result.getString(3)%>
		</td>
		<td>
			<%=result.getString(4)%>
		</td>
		<td>
			<%=result.getString(5)%>
		</td>
		<td>
				<a href="updateController?id=<%=result.getString(1)%>">update</a>
			</td>
			<td>
				<a href="deleteController?id=<%=result.getString(1)%>">delete</a>
			</td>
	</tr>	
		<%}
		%>
		
	</table>
	
</body>
</html>