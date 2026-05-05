package My_Package;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/edit")
public class EditEmployeeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));

        PrintWriter out = res.getWriter();
        res.setContentType("text/html");

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM employee WHERE id=?"
            );

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                out.println("<h2>Edit Employee</h2>");
                out.println("<form action='update' method='post'>");

                out.println("<input type='hidden' name='id' value='" + rs.getInt(1) + "'>");
                out.println("Name: <input type='text' name='name' value='" + rs.getString(2) + "'><br><br>");
                out.println("Salary: <input type='text' name='salary' value='" + rs.getDouble(3) + "'><br><br>");
                out.println("Department: <input type='text' name='dept' value='" + rs.getString(4) + "'><br><br>");

                out.println("<input type='submit' value='Update'>");
                out.println("</form>");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}