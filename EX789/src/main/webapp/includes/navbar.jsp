<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<div class="navbar">
    <a class="brand" href="loadProducts">Murach CD Store</a>
    <div class="nav-links">
        <a href="loadProducts">CD Catalog</a>
        <a href="cart?action=viewCart">
            Cart (<c:out value="${empty sessionScope.cart ? 0 : sessionScope.cart.count}"/>)
        </a>
        <a href="emailList?action=join&amp;mode=account">Customer Email</a>
        <a href="download?action=viewCookies">Cookies</a>
    </div>
    <div class="user-pill">
        <c:choose>
            <c:when test="${not empty sessionScope.user.email}">
                <span><c:out value="${sessionScope.user.email}"/></span>
                <a href="download?action=logout" title="Clear current session user">[Switch]</a>
            </c:when>
            <c:when test="${cookie.firstNameCookie.value != null}">
                <span>Hi, <c:out value="${cookie.firstNameCookie.value}"/></span>
            </c:when>
            <c:otherwise>
                <span>Guest</span>
            </c:otherwise>
        </c:choose>
    </div>
</div>
