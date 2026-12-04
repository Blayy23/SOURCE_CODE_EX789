package murach.util;

import java.text.Normalizer;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletResponse;
import murach.business.User;

public class CookieUtil {

    private static final int TWO_YEARS_SECONDS = 60 * 60 * 24 * 365 * 2;

    public static String getCookieValue(Cookie[] cookies, String cookieName) {
        String cookieValue = "";
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (cookieName.equals(cookie.getName())) {
                    cookieValue = cookie.getValue();
                }
            }
        }
        return cookieValue;
    }

    /**
     * Converts arbitrary input into an RFC 6265 safe cookie token for Tomcat 9.
     * Pure ASCII single-word values (e.g. "An", "John", emails) remain unchanged.
     */
    public static String toSafeCookieValue(String raw) {
        if (raw == null || raw.trim().isEmpty()) {
            return "";
        }
        String normalized = Normalizer.normalize(raw.trim(), Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .replace('đ', 'd')
                .replace('Đ', 'D');
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < normalized.length(); i++) {
            char ch = normalized.charAt(i);
            if (ch == ' ') {
                sb.append('_');
            } else if (ch >= 0x21 && ch <= 0x7E
                    && ch != '"' && ch != ',' && ch != ';' && ch != '\\') {
                sb.append(ch);
            }
        }
        return sb.toString();
    }

    public static void saveUserCookies(HttpServletResponse response, User user) {
        Cookie emailCookie = new Cookie("emailCookie", toSafeCookieValue(user.getEmail()));
        emailCookie.setMaxAge(TWO_YEARS_SECONDS);
        emailCookie.setPath("/");
        response.addCookie(emailCookie);

        Cookie firstNameCookie = new Cookie("firstNameCookie", toSafeCookieValue(user.getFirstName()));
        firstNameCookie.setMaxAge(TWO_YEARS_SECONDS);
        firstNameCookie.setPath("/");
        response.addCookie(firstNameCookie);
    }
}
