<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Customer Registration</title>
    <link rel="stylesheet" href="styles/main.css" type="text/css">
</head>
<body>
    <c:choose>
        <c:when test="${sessionScope.pendingFlow == 'download'}">
            <h1>Download registration</h1>
            <p>
                To register for our downloads
                <c:if test="${not empty sessionScope.product}">
                    (<b><c:out value="${sessionScope.product.description}"/></b>)
                </c:if>,
                enter your name and email address below. Then, click on the Submit button.
            </p>
            <c:set var="formTarget" value="download"/>
            <c:set var="formAction" value="registerUser"/>
            <c:set var="submitLabel" value="Register"/>
        </c:when>
        <c:when test="${sessionScope.pendingFlow == 'checkout'}">
            <h1>Checkout - Enter your email</h1>
            <p>
                To place your order (<c:out value="${sessionScope.cart.count}"/> item(s),
                Total: <b><c:out value="${sessionScope.cart.totalCurrencyFormat}"/></b>),
                please enter your email and contact information below.
            </p>
            <c:set var="formTarget" value="emailList"/>
            <c:set var="formAction" value="add"/>
            <c:set var="submitLabel" value="Confirm Order"/>
        </c:when>
        <c:otherwise>
            <h1>Join our email list</h1>
            <p>To join our email list, enter your name and email address below.</p>
            <c:set var="formTarget" value="emailList"/>
            <c:set var="formAction" value="add"/>
            <c:set var="submitLabel" value="Join Now"/>
        </c:otherwise>
    </c:choose>

    <!-- Exercise 8-1 Step 3 & Exercise 9-1 Step 4: EL pre-fill escaped with c:out -->
    <form action="${formTarget}" method="post">
        <input type="hidden" name="action" value="${formAction}">

        <label>Email:</label>
        <input type="email" name="email" value="<c:out value='${sessionScope.user.email}'/>" required><br>

        <label>First Name:</label>
        <input type="text" name="firstName" value="<c:out value='${sessionScope.user.firstName}'/>" required><br>

        <label>Last Name:</label>
        <input type="text" name="lastName" value="<c:out value='${sessionScope.user.lastName}'/>" required><br>

        <label>Address:</label>
        <input type="text" name="address" value="<c:out value='${sessionScope.user.address}'/>"><br>

        <label>&nbsp;</label>
        <input type="checkbox" name="wantUpdates" value="Yes"
               ${empty sessionScope.user.wantUpdates || sessionScope.user.wantUpdates == 'Yes' ? 'checked' : ''}>
        Yes, send me email updates<br><br>

        <label>&nbsp;</label>
        <input type="submit" value="${submitLabel}">
    </form>

    <p class="nav-links">
        <c:if test="${sessionScope.pendingFlow == 'checkout'}">
            <a href="cart?action=viewCart">Back to Cart</a>
        </c:if>
        <a href="loadProducts">Back to CD List</a>
    </p>
</body>
</html>
