package murach.cart;

import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import murach.business.Product;
import murach.business.User;
import murach.data.ProductIO;
import murach.data.UserIO;
import murach.util.CookieUtil;

public class ProductsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        ServletContext sc = getServletContext();

        String productPath = sc.getRealPath("/WEB-INF/products.txt");
        ArrayList<Product> products = ProductIO.getProducts(productPath);
        session.setAttribute("products", products);

        if (session.getAttribute("user") == null) {
            String email = CookieUtil.getCookieValue(request.getCookies(), "emailCookie");
            if (email != null && !email.isEmpty()) {
                String emailPath = sc.getRealPath("/WEB-INF/EmailList.txt");
                User savedUser = UserIO.getUser(email, emailPath);
                if (savedUser != null) {
                    session.setAttribute("user", savedUser);
                }
            }
        }

        sc.getRequestDispatcher("/index.jsp")
                .forward(request, response);
    }
}
