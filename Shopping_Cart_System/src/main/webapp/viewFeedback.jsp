<%@ page import="java.sql.*" %>
<!DOCTYPE html>
<html>
<head>
    <title>View Feedback</title>
</head>
<body>

<h2>All Feedback</h2>

<%
try {
    Class.forName("com.mysql.cj.jdbc.Driver");

    Connection con = DriverManager.getConnection(
        "jdbc:mysql://localhost:3306/feedbackdb",
        "root",
        "Jack@121xz"
    );

    Statement stmt = con.createStatement();
    ResultSet rs = stmt.executeQuery("SELECT * FROM feedback");

%>

<table border="1">
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Email</th>
        <th>Message</th>
    </tr>

<%
    while (rs.next()) {
%>
    <tr>
        <td><%= rs.getInt("id") %></td>
        <td><%= rs.getString("name") %></td>
        <td><%= rs.getString("email") %></td>
        <td><%= rs.getString("message") %></td>
    </tr>
<%
    }

    con.close();

} catch (Exception e) {
    out.println("Error: " + e.getMessage());
}
%>

</table>

<br>
<a href="feedback.jsp">Back to Feedback Form</a>

</body>
</html>