package My_Package;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/hello")
public class HelloServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            String val1 = request.getParameter("n1");
            String val2 = request.getParameter("n2");

            int num1 = Integer.parseInt(val1);
            int num2 = Integer.parseInt(val2);

            int sum = num1 + num2;

            out.println("<html><body>");
            out.println("<h2>Result:</h2>");
            out.println("<p>Sum of " + num1 + " and " + num2 + " is: <b>" + sum + "</b></p>");
            out.println("</body></html>");

        } catch (Exception e) {
            out.println("<h3 style='color:red;'>Invalid Input! Please enter numbers only.</h3>");
        }
    }
}