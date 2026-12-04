<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<form action="cart" method="post">
    <input type="hidden" name="action" value="cart">
    <input type="hidden" name="productCode" value="<c:out value='${sessionScope.product.code}'/>">
    <input type="submit" value="Add This CD to Cart (<c:out value='${sessionScope.product.priceCurrencyFormat}'/>)">
</form>
<p><a href="download?action=viewAlbums">View list of albums</a></p>
<p><a href="download?action=viewCookies">View all cookies</a></p>
