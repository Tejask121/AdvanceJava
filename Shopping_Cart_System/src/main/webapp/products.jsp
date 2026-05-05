<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html>
<head>
    <title>Products</title>
</head>
<body>

<h2>Product List</h2>

<form action="CartServlet" method="post">
    <input type="checkbox" name="product" value="Laptop"> Laptop <br>
    <input type="checkbox" name="product" value="Mobile"> Mobile <br>
    <input type="checkbox" name="product" value="Headphones"> Headphones <br>
    <input type="checkbox" name="product" value="Keyboard"> Keyboard <br><br>

    <input type="submit" name="action" value="Add to Cart">
</form>

<br>
<a href="cart.jsp">View Cart</a>

</body>
</html>