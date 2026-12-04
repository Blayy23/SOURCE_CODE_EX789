<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Downloads</title>
    <link rel="stylesheet" href="styles/main.css" type="text/css">
</head>
<body>
    <h1>Downloads</h1>
    <h2><c:out value="${sessionScope.product.description}"/></h2>

    <table>
        <tr>
            <th>Song title</th>
            <th>Audio Format</th>
        </tr>
        <tr>
            <td>You Are a Star</td>
            <td><a href="sound/<c:out value='${sessionScope.product.code}'/>/star.mp3">MP3 (3s)</a></td>
        </tr>
        <tr>
            <td>Don't Make No Difference</td>
            <td><a href="sound/<c:out value='${sessionScope.product.code}'/>/no_difference.mp3">MP3 (3s)</a></td>
        </tr>
    </table>

    <jsp:include page="/includes/download_actions.jsp"/>
</body>
</html>
