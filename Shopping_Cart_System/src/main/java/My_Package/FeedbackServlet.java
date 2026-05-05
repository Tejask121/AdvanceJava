package My_Package;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.sql.*;

@WebServlet("/FeedbackServlet")
public class FeedbackServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String message = request.getParameter("message");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            // JDBC connection
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/feedbackdb",
                "root",
                "Jack@121xz"
            );

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO feedback(name,email,message) VALUES (?,?,?)"
            );

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, message);

            int i = ps.executeUpdate();

            if (i > 0) {
                out.println("<h3 style='color:green'>Feedback Submitted Successfully!</h3>");
            } else {
                out.println("<h3 style='color:red'>Submission Failed!</h3>");
            }

            con.close();

        } catch (Exception e) {
            out.println("<h3 style='color:red'>Error: " + e.getMessage() + "</h3>");
        }
    }
}