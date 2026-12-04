<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Your cart</title>
    <link rel="stylesheet" href="styles/main.css" type="text/css">
</head>
<body>
    <h1>Your cart</h1>

    <c:if test="${not empty requestScope.cartMessage}">
        <p class="notice"><c:out value="${requestScope.cartMessage}"/></p>
    </c:if>

    <c:choose>
        <c:when test="${empty sessionScope.cart || empty sessionScope.cart.items}">
            <p>Your cart is empty.</p>
            <form action="cart" method="post">
                <input type="hidden" name="action" value="shop">
                <input type="submit" value="Continue Shopping">
            </form>
        </c:when>
        <c:otherwise>
            <table>
                <tr>
                    <th>Quantity</th>
                    <th>Description</th>
                    <th class="right">Price</th>
                    <th class="right">Amount</th>
                    <th></th>
                </tr>
                <c:forEach var="item" items="${sessionScope.cart.items}">
                    <tr>
                        <td>
                            <!-- Exercise 7-3 Step 7: Update uses HTTP POST -->
                            <form class="inline-form" action="cart" method="post">
                                <input type="hidden" name="action" value="cart">
                                <input type="hidden" name="productCode"
                                       value="<c:out value='${item.product.code}'/>">
                                <input type="text" name="quantity" id="quantity"
                                       value="<c:out value='${item.quantity}'/>">
                                <input type="submit" value="Update">
                            </form>
                        </td>
                        <td><c:out value="${item.product.description}"/></td>
                        <td class="right"><c:out value="${item.product.priceCurrencyFormat}"/></td>
                        <td class="right"><c:out value="${item.totalCurrencyFormat}"/></td>
                        <td>
                            <!-- Exercise 7-3 Step 3 & 6: Remove link uses URL rewriting (HTTP GET) -->
                            <a href="cart?action=cart&amp;productCode=<c:out value='${item.product.code}'/>&amp;quantity=0">Remove Item</a>
                        </td>
                    </tr>
                </c:forEach>
                <tr>
                    <th colspan="3" class="right">Total:</th>
                    <th class="right"><c:out value="${sessionScope.cart.totalCurrencyFormat}"/></th>
                    <th></th>
                </tr>
            </table>

            <p><b>To change the quantity</b>, enter the new quantity and click on the Update button</p>

            <form action="cart" method="post">
                <input type="hidden" name="action" value="shop">
                <input type="submit" value="Continue Shopping">
            </form>
            <form action="cart" method="post">
                <input type="hidden" name="action" value="checkout">
                <input type="submit" value="Checkout">
            </form>
        </c:otherwise>
    </c:choose>
</body>
</html>
