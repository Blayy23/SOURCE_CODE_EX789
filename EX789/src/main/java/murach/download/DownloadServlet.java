package murach.download;

import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import murach.business.Product;
import murach.business.User;
import murach.data.ProductIO;
import murach.data.UserIO;
import murach.util.CookieUtil;

public class DownloadServlet extends HttpServlet {

    @Override
    public void doGet(HttpServletRequest request,
                      HttpServletResponse response)
            throws IOException, ServletException {

        String action = request.getParameter("action");
        if (action == null) {
            action = "viewAlbums";
        }

        String url = "/index.jsp";
        if (action.equals("viewAlbums")) {
            HttpSession session = request.getSession();
            if (session.getAttribute("products") == null) {
                String productPath = getServletContext().getRealPath("/WEB-INF/products.txt");
                session.setAttribute("products", ProductIO.getProducts(productPath));
            }
            url = "/index.jsp";
        } else if (action.equals("checkUser")) {
            url = checkUser(request, response);
        } else if (action.equals("viewCookies")) {
            url = "/view_cookies.jsp";
        } else if (action.equals("deleteCookies")) {
            url = deleteCookies(request, response);
        } else if (action.equals("logout")) {
            request.getSession().removeAttribute("user");
            url = "/index.jsp";
        }

        getServletContext()
                .getRequestDispatcher(url)
                .forward(request, response);
    }

    @Override
    public void doPost(HttpServletRequest request,
                       HttpServletResponse response)
            throws IOException, ServletException {

        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        String url = "/index.jsp";
        if (action != null && action.equals("registerUser")) {
            url = registerUser(request, response);
        }

        getServletContext()
                .getRequestDispatcher(url)
                .forward(request, response);
    }

    private String checkUser(HttpServletRequest request,
                             HttpServletResponse response) throws IOException {

        String productCode = request.getParameter("productCode");
        if (productCode == null || productCode.trim().isEmpty()) {
            return "/index.jsp";
        }

        HttpSession session = request.getSession();
        ServletContext sc = this.getServletContext();
        String productPath = sc.getRealPath("/WEB-INF/products.txt");
        Product product = ProductIO.getProduct(productCode, productPath);
        if (product == null) {
            return "/index.jsp";
        }
        // Exercise 7-2 Step 2: store Product object in session
        session.setAttribute("product", product);

        User user = (User) session.getAttribute("user");
        if (user == null) {
            Cookie[] cookies = request.getCookies();
            String emailAddress = CookieUtil.getCookieValue(cookies, "emailCookie");
            if (emailAddress == null || emailAddress.isEmpty()) {
                session.setAttribute("pendingFlow", "download");
                return "/register.jsp";
            }
            String emailPath = sc.getRealPath("/WEB-INF/EmailList.txt");
            user = UserIO.getUser(emailAddress, emailPath);
            if (user == null) {
                session.setAttribute("pendingFlow", "download");
                return "/register.jsp";
            }
            session.setAttribute("user", user);
        }
        return "/" + product.getCode() + "_download.jsp";
    }

    private String registerUser(HttpServletRequest request,
                                HttpServletResponse response) throws IOException {

        String email = request.getParameter("email");
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String address = request.getParameter("address");
        String wantUpdates = request.getParameter("wantUpdates") != null ? "Yes" : "No";

        User user = new User(firstName, lastName, email, address, wantUpdates);

        ServletContext sc = getServletContext();
        String path = sc.getRealPath("/WEB-INF/EmailList.txt");
        UserIO.saveOrUpdate(user, path);
        ArrayList<User> users = UserIO.getUsers(path);

        HttpSession session = request.getSession();
        session.setAttribute("user", user);
        session.setAttribute("users", users);

        CookieUtil.saveUserCookies(response, user);

        // Exercise 7-2 Step 3: get Product from session to build Download URL
        Product product = (Product) session.getAttribute("product");
        if (product == null) {
            return "/index.jsp";
        }
        return "/" + product.getCode() + "_download.jsp";
    }

    private String deleteCookies(HttpServletRequest request,
                                 HttpServletResponse response) {
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (!"JSESSIONID".equalsIgnoreCase(cookie.getName())) {
                    cookie.setMaxAge(0);
                    cookie.setPath("/");
                    response.addCookie(cookie);
                }
            }
        }
        return "/delete_cookies.jsp";
    }
}
