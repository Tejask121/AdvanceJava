package My_Package;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.util.*;

@WebServlet("/CartServlet")
public class CartServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String[] selectedProducts = request.getParameterValues("product");
        String action = request.getParameter("action");

        HttpSession session = request.getSession();

        // Get cart from session
        List<String> cart = (List<String>) session.getAttribute("cart");

        if (cart == null) {
            cart = new ArrayList<>();
        }

        if (action.equals("Add to Cart") && selectedProducts != null) {
            for (String product : selectedProducts) {
                cart.add(product);
            }
        }

        // Save cart back to session
        session.setAttribute("cart", cart);

        response.sendRedirect("cart.jsp");
    }
}