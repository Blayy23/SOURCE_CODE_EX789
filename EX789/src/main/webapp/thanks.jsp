<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Order &amp; Email Confirmation</title>
    <link rel="stylesheet" href="styles/main.css" type="text/css">
</head>
<body>
    <c:choose>
        <c:when test="${not empty sessionScope.cart && not empty sessionScope.cart.items}">
            <h1>Thanks for your order</h1>
            <p>Here is your order and email information:</p>
        </c:when>
        <c:otherwise>
            <h1>Thanks for joining our email list</h1>
            <p>Here is the information that you entered:</p>
        </c:otherwise>
    </c:choose>

    <!-- Exercise 8-1 Step 9: Explicitly specify sessionScope for user attributes -->
    <label>Email:</label>
    <span><c:out value="${sessionScope.user.email}"/></span><br>
    <label>First Name:</label>
    <span><c:out value="${sessionScope.user.firstName}"/></span><br>
    <label>Last Name:</label>
    <span><c:out value="${sessionScope.user.lastName}"/></span><br>
    <c:if test="${not empty sessionScope.user.address}">
        <label>Address:</label>
        <span><c:out value="${sessionScope.user.address}"/></span><br>
    </c:if>
    <label>Email Updates:</label>
    <span><c:out value="${sessionScope.user.wantUpdates}"/></span><br><br>

    <c:if test="${not empty sessionScope.cart && not empty sessionScope.cart.items}">
        <h2>Ordered CDs</h2>
        <table>
            <tr>
                <th>Quantity</th>
                <th>Description</th>
                <th class="right">Price</th>
                <th class="right">Amount</th>
            </tr>
            <c:forEach var="item" items="${sessionScope.cart.items}">
                <tr>
                    <td><c:out value="${item.quantity}"/></td>
                    <td><c:out value="${item.product.description}"/></td>
                    <td class="right"><c:out value="${item.product.priceCurrencyFormat}"/></td>
                    <td class="right"><c:out value="${item.totalCurrencyFormat}"/></td>
                </tr>
            </c:forEach>
            <tr>
                <th colspan="3" class="right">Total:</th>
                <th class="right"><c:out value="${sessionScope.cart.totalCurrencyFormat}"/></th>
            </tr>
        </table>
    </c:if>

    <p>To edit your email information, click on the Return button shown below.</p>

    <form action="emailList" method="post">
        <input type="hidden" name="action" value="join">
        <input type="submit" value="Return">
    </form>

    <form action="emailList" method="post">
        <input type="hidden" name="action" value="finishOrder">
        <input type="submit" value="Finish &amp; Back to CD List">
    </form>

    <!-- Exercise 8-1 Step 7 & 9: currentDate, first two users, and custServEmail -->
    <p>This email address was added to our list on <c:out value="${requestScope.currentDate}"/></p>

    <p>The first address on our list is <c:out value="${sessionScope.users[0].email}"/><br>
       The second address on our list is <c:out value="${sessionScope.users[1].email}"/></p>

    <p>For customer service, contact <c:out value="${initParam.custServEmail}"/></p>
</body>
</html>
