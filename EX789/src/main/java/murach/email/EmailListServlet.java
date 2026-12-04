package murach.email;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import murach.business.Cart;
import murach.business.Product;
import murach.business.User;
import murach.data.ProductIO;
import murach.data.UserIO;
import murach.util.CookieUtil;

public class EmailListServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        HttpSession session = request.getSession();
        ServletContext sc = getServletContext();

        String action = request.getParameter("action");
        if (action == null) {
            action = "join";
        }

        String url = "/register.jsp";
        if (action.equals("join")) {
            // Exercise 8-1 Step 2 & 8: return to form with user's data still in session
            String mode = request.getParameter("mode");
            if (mode != null && !mode.isEmpty()) {
                session.setAttribute("pendingFlow", mode);
            } else if (session.getAttribute("pendingFlow") == null) {
                session.setAttribute("pendingFlow", "account");
            }
            url = "/register.jsp";
        } else if (action.equals("add")) {
            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");
            String email = request.getParameter("email");
            String address = request.getParameter("address");
            String wantUpdates = request.getParameter("wantUpdates") != null ? "Yes" : "No";

            User user = new User(firstName, lastName, email, address, wantUpdates);

            String emailPath = sc.getRealPath("/WEB-INF/EmailList.txt");
            UserIO.saveOrUpdate(user, emailPath);
            ArrayList<User> users = UserIO.getUsers(emailPath);

            // Exercise 8-1 Step 5: store user & ArrayList<User> in session
            session.setAttribute("user", user);
            session.setAttribute("users", users);

            CookieUtil.saveUserCookies(response, user);

            url = "/thanks.jsp";
        } else if (action.equals("finishOrder")) {
            Cart cart = (Cart) session.getAttribute("cart");
            if (cart != null) {
                cart.clear();
            }
            session.removeAttribute("pendingFlow");
            if (session.getAttribute("products") == null) {
                String productPath = sc.getRealPath("/WEB-INF/products.txt");
                ArrayList<Product> products = ProductIO.getProducts(productPath);
                session.setAttribute("products", products);
            }
            url = "/index.jsp";
        }

        // Exercise 8-1 Step 5: store currentDate as a request attribute
        Date currentDate = new Date();
        request.setAttribute("currentDate", currentDate);

        sc.getRequestDispatcher(url).forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}
