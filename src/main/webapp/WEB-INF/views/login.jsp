<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <title>Login Page</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/login.css">
</head>
<body>

<h2>Login Page</h2>

<form action="${pageContext.request.contextPath}/spring/login" method="post">

    <!-- Error message from controller -->
    <c:if test="${not empty errorMessage}">
        <div class="error">${errorMessage}</div>
    </c:if>

    <c:if test="${not empty usernameError}">
        <div class="error">${usernameError}</div>
    </c:if>

    <c:if test="${not empty passwordError}">
        <div class="error">${passwordError}</div>
    </c:if>

    <label>Username</label><br>
    <input type="text" name="username" placeholder="Username"><br><br>

    <label>Password</label><br>
    <input type="password" name="password" placeholder="password@123"><br><br>

    <button type="submit">Login</button>
</form>

</body>
</html>
