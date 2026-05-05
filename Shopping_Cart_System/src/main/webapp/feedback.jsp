<!DOCTYPE html>
<html>
<head>
    <title>Feedback Form</title>
</head>
<body>

<h2>Give Your Feedback</h2>

<form action="FeedbackServlet" method="post">
    Name: <input type="text" name="name" required><br><br>
    Email: <input type="email" name="email" required><br><br>
    Message:<br>
    <textarea name="message" rows="5" cols="30" required></textarea><br><br>

    <input type="submit" value="Submit Feedback">
</form>

<br>
<a href="viewFeedback.jsp">View Feedback</a>

</body>
</html>