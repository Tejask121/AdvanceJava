package My_Package;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class LoginServlet
 */
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			String jdbcUrl = "jdbc:mysql://localhost:3306/user1"; // Replace with your database URL
			String username1 = "root"; // Replace with your database username
			String password1 = "Jack@121xz"; // Replace with your database password

			//Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/user","root","shweta@123");
			Connection connection = DriverManager.getConnection(jdbcUrl, username1, password1);
			String username = request.getParameter("username");
			String password = request.getParameter("password");
			String query = "select uname from Signup where uname=? and password=?";
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(1, username);
			ps.setString(2, password);
			ResultSet rs=ps.executeQuery();
			if(rs.next())
			{
				RequestDispatcher rd = request.getRequestDispatcher("welcome.jsp");
			rd.forward(request, response);				
					
			}
			else {
				//out.println("<font color =red size=18>Login Failed!!<br>");
				//out.println("<a href=Login.jsp>Try Again!!</a>");
				response.sendRedirect("Login.jsp?error=1");
				System.out.println("Errr found");
			}

		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
