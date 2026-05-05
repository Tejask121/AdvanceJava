package My_Package;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/add")
public class AddEmployeeServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String name = req.getParameter("name");
        double salary = Double.parseDouble(req.getParameter("salary"));
        String dept = req.getParameter("dept");

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO employee(name, salary, department) VALUES(?,?,?)"
            );

            ps.setString(1, name);
            ps.setDouble(2, salary);
            ps.setString(3, dept);

            ps.executeUpdate();

            res.sendRedirect("view");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}