package My_Package;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/lifecycle")   // URL mapping
public class LifeCycleServlet extends HttpServlet {
    
    @Override
    public void init() throws ServletException {
        System.out.println("=== init() method called ===");
    }
    
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        System.out.println("=== service() method called ===");
        super.service(req, resp);
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        System.out.println("=== doGet() method called ===");
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Servlet Life Cycle Demo</h2>");
        out.println("<p>Check server console for lifecycle methods output.</p>");
        out.println("<p>init() → called once</p>");
        out.println("<p>service() → called every request</p>");
        out.println("<p>doGet() → handles GET request</p>");
        out.println("</body></html>");
    }
    
    @Override
    public void destroy() {
        System.out.println("=== destroy() method called ===");
    }
}