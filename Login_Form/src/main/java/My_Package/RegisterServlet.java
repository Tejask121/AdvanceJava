package My_Package;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.util.*;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    // In-memory storage
    private static List<String> users = new ArrayList<>();

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String gender = request.getParameter("gender");

        // Store data (simple format)
        String userData = "Name: " + name + ", Email: " + email +
                          ", Gender: " + gender;

        users.add(userData);

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Confirmation message
        out.println("<h2 style='color:green'>Registration Successful!</h2>");
        out.println("<h3>Your Details:</h3>");
        out.println("<p>" + userData + "</p>");
    }
}