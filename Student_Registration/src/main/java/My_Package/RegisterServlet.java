package My_Package;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.sql.*;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get form data
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String course = request.getParameter("course");
        String roll = request.getParameter("roll"); // FIXED

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            // Load JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to database
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/studentdb", "root", "Jack@121xz");

            // Insert query
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO students1(name, email, course, roll_no) VALUES (?, ?, ?, ?)");

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, course);
            ps.setString(4, roll);

            int i = ps.executeUpdate();

            // Output result
            if (i > 0) {
                out.println("<h3 style='color:green'>Registration Successful!</h3>");
            } else {
                out.println("<h3 style='color:red'>Registration Failed!</h3>");
            }

            con.close();

        } catch (Exception e) {
            out.println("<h3 style='color:red'>Error: " + e.getMessage() + "</h3>");
        }
    }
}