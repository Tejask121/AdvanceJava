package My_Package;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // Hardcoded credentials
        String validUser = "admin";
        String validPass = "1234";

        if (username.equals(validUser) && password.equals(validPass)) {
            // Redirect to welcome page
            response.sendRedirect("welcome.jsp");
        } else {
            // Show error
            response.setContentType("text/html");
            PrintWriter out = response.getWriter();
            out.println("<h3 style='color:red'>Invalid Username or Password!</h3>");
        }
    }
}