package murach.cart;

import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import murach.business.Cart;
import murach.business.LineItem;
import murach.business.Product;
import murach.business.User;
import murach.data.ProductIO;
import murach.data.UserIO;
import murach.util.CookieUtil;

public class CartServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        ServletContext sc = getServletContext();
        HttpSession session = request.getSession();

        String action = request.getParameter("action");
        if (action == null) {
            action = "cart";
        }

        String url = "/index.jsp";
        if (action.equals("shop")) {
            ensureProductsLoaded(session, sc);
            url = "/index.jsp";
        } else if (action.equals("viewCart")) {
            url = "/cart.jsp";
        } else if (action.equals("cart")) {
            String productCode = request.getParameter("productCode");
            String quantityString = request.getParameter("quantity");

            final Object lock = session.getId().intern();
            synchronized (lock) {
                Cart cart = (Cart) session.getAttribute("cart");
                if (cart == null) {
                    cart = new Cart();
                }

                String path = sc.getRealPath("/WEB-INF/products.txt");
                Product product = ProductIO.getProduct(productCode, path);

                if (product != null) {
                    int quantity = resolveQuantity(cart, product.getCode(), quantityString);
                    LineItem lineItem = new LineItem();
                    lineItem.setProduct(product);
                    lineItem.setQuantity(quantity);

                    if (quantity > 0) {
                        cart.addItem(lineItem);
                    } else {
                        cart.removeItem(lineItem);
                    }
                }
                session.setAttribute("cart", cart);
            }
            url = "/cart.jsp";
        } else if (action.equals("checkout")) {
            Cart cart = (Cart) session.getAttribute("cart");
            if (cart == null || cart.getCount() == 0) {
                request.setAttribute("cartMessage", "Giỏ hàng đang trống. Vui lòng chọn ít nhất 1 CD trước khi đặt hàng.");
                url = "/cart.jsp";
            } else {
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
                session.setAttribute("pendingFlow", "checkout");
                url = "/register.jsp";
            }
        }

        sc.getRequestDispatcher(url).forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }

    private int resolveQuantity(Cart cart, String code, String quantityString) {
        if (quantityString == null) {
            for (LineItem existing : cart.getItems()) {
                if (existing.getProduct().getCode().equalsIgnoreCase(code)) {
                    return existing.getQuantity() + 1;
                }
            }
            return 1;
        }
        try {
            int parsed = Integer.parseInt(quantityString.trim());
            return parsed < 0 ? 1 : parsed;
        } catch (NumberFormatException nfe) {
            return 1;
        }
    }

    private void ensureProductsLoaded(HttpSession session, ServletContext sc) {
        if (session.getAttribute("products") == null) {
            String path = sc.getRealPath("/WEB-INF/products.txt");
            ArrayList<Product> products = ProductIO.getProducts(path);
            session.setAttribute("products", products);
        }
    }
}
