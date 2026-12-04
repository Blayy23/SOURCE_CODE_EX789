<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:if test="${empty sessionScope.products}">
    <c:redirect url="/loadProducts"/>
</c:if>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Murach CD Store</title>
    <link rel="stylesheet" href="styles/main.css" type="text/css">
</head>
<body>
    <h1>CD List</h1>

    
    <c:if test="${cookie.firstNameCookie.value != null}">
        <p>Welcome back, <b><c:out value="${cookie.firstNameCookie.value}"/></b></p>
    </c:if>

   
    <table>
        <tr>
            <th>Description</th>
            <th class="right">Price</th>
            <th>Sample MP3</th>
            <th></th>
        </tr>
        <c:forEach var="product" items="${sessionScope.products}">
            <tr>
                <td><c:out value="${product.description}"/></td>
                <td class="right"><c:out value="${product.priceCurrencyFormat}"/></td>
                <td>
                    <a href="download?action=checkUser&amp;productCode=<c:out value='${product.code}'/>">
                        Listen MP3
                    </a>
                </td>
                <td>
                    <form class="inline-form" action="cart" method="post">
                        <input type="hidden" name="action" value="cart">
                        <input type="hidden" name="productCode" value="<c:out value='${product.code}'/>">
                        <input type="submit" value="Add To Cart">
                    </form>
                </td>
            </tr>
        </c:forEach>
    </table>

    <p class="nav-links">
        <a href="cart?action=viewCart">View Cart (<c:out value="${empty sessionScope.cart ? 0 : sessionScope.cart.count}"/>)</a>
        <a href="emailList?action=join&amp;mode=account">Customer Email</a>
        <a href="download?action=viewCookies">View Cookies</a>
    </p>
</body>
</html>
