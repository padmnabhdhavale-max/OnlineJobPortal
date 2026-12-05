<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Register - Online Job Portal</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<nav class="navbar">
    <h2>Online Job Portal</h2>
    <div>
        <a href="${pageContext.request.contextPath}/">Home</a>
        <a href="${pageContext.request.contextPath}/jobs">Find Jobs</a>
        <a href="${pageContext.request.contextPath}/login">Login</a>
    </div>
</nav>

<div class="auth-container">

    <h2>Create Your Account</h2>

    <c:if test="${not empty error}">
        <p class="error"><c:out value="${error}"/></p>
    </c:if>

    <form action="${pageContext.request.contextPath}/register" method="post">

        <label>Full Name</label>
        <input type="text" name="name"
               placeholder="Enter your name" required>

        <label>Email Address</label>
        <input type="email" name="email"
               placeholder="Enter your email" required>

        <label>Password</label>
        <input type="password" name="password"
               placeholder="Create password" required>

        <label>Register As</label>
        <select name="role" required>
            <option value="">Select Role</option>
            <option value="JOB_SEEKER">Job Seeker</option>
            <option value="EMPLOYER">Employer</option>
        </select>

        <button type="submit" class="btn">Register</button>

    </form>

    <p>Already have an account?
        <a href="${pageContext.request.contextPath}/login">
            Login Here
        </a>
    </p>

</div>

</body>
</html>
