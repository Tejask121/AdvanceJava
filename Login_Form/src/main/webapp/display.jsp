<%@ page language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Display Data</title>
</head>
<body>

<h2>User Details</h2>

<%
    String name = request.getParameter("name");
    String email = request.getParameter("email");
%>

Name: <%= name %> <br><br>
Email: <%= email %>

</body>
</html>