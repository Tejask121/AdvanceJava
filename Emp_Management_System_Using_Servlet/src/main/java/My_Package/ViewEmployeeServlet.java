package My_Package;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/view")
public class ViewEmployeeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        PrintWriter out = res.getWriter();
        res.setContentType("text/html");

        out.println("<h2>Employee List</h2>");
        out.println("<a href='addEmployee.html'>Add New</a><br><br>");

        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM employee");

            out.println("<table border='1'>");
            out.println("<tr><th>ID</th><th>Name</th><th>Salary</th><th>Department</th><th>Action</th></tr>");

            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>" + rs.getInt(1) + "</td>");
                out.println("<td>" + rs.getString(2) + "</td>");
                out.println("<td>" + rs.getDouble(3) + "</td>");
                out.println("<td>" + rs.getString(4) + "</td>");
                out.println("<td><a href='edit?id=" + rs.getInt(1) + "'>Edit</a> | "
                        + "<a href='delete?id=" + rs.getInt(1) + "'>Delete</a></td>");
                out.println("</tr>");
            }

            out.println("</table>");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}