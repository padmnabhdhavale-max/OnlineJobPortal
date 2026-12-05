<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Login - Online Job Portal</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<nav class="navbar">
    <h2>Online Job Portal</h2>
    <div>
        <a href="${pageContext.request.contextPath}/">Home</a>
        <a href="${pageContext.request.contextPath}/jobs">Find Jobs</a>
        <a href="${pageContext.request.contextPath}/register">Register</a>
    </div>
</nav>

<div class="auth-container">

    <h2>Welcome Back!</h2>

    <c:if test="${param.registered != null}">
        <p class="success">Registration successful! Please login.</p>
    </c:if>

    <c:if test="${not empty error}">
        <p class="error"><c:out value="${error}"/></p>
    </c:if>

    <form action="${pageContext.request.contextPath}/login" method="post">

        <label>Email Address</label>
        <input type="email" name="email"
               placeholder="Enter your email" required>

        <label>Password</label>
        <input type="password" name="password"
               placeholder="Enter your password" required>

        <button type="submit" class="btn">Login</button>

    </form>

    <p>Don't have an account?
        <a href="${pageContext.request.contextPath}/register">
            Register Here
        </a>
    </p>

</div>

</body>
</html>
