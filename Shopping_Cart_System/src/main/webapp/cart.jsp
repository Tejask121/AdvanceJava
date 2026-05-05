<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html>
<head>
    <title>Your Cart</title>
</head>
<body>

<h2>Your Shopping Cart</h2>

<%
    List<String> cart = (List<String>) session.getAttribute("cart");

    if (cart == null || cart.isEmpty()) {
%>
        <p>Cart is empty!</p>
<%
    } else {
%>
        <ul>
<%
        for (String item : cart) {
%>
            <li><%= item %></li>
<%
        }
%>
        </ul>
<%
    }
%>

<br>
<a href="products.jsp">Back to Products</a>

</body>
</html>