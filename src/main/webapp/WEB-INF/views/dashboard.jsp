<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Dashboard - Online Job Portal</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<nav class="navbar">
    <h2>Online Job Portal</h2>
    <div>
        <a href="${pageContext.request.contextPath}/">Home</a>
        <a href="${pageContext.request.contextPath}/jobs">Find Jobs</a>
        <a href="${pageContext.request.contextPath}/logout">Logout</a>
    </div>
</nav>

<div class="container">

    <h1>Welcome, <c:out value="${user.name}"/>!</h1>

    <p>Your Role:
        <strong><c:out value="${user.role}"/></strong>
    </p>

    <c:if test="${user.role == 'EMPLOYER'}">
        <div style="margin-top: 25px;">
            <h2>Employer Dashboard</h2>

            <a href="${pageContext.request.contextPath}/jobs/new" class="btn">Post New Job</a>
            <a href="${pageContext.request.contextPath}/my-jobs" class="btn">My Jobs</a>
            <a href="${pageContext.request.contextPath}/received-applications" class="btn">
                Received Applications
            </a>
        </div>
    </c:if>

    <c:if test="${user.role == 'JOB_SEEKER'}">
        <div style="margin-top: 25px;">
            <h2>Job Seeker Dashboard</h2>

            <a href="${pageContext.request.contextPath}/jobs" class="btn">Find Jobs</a>
            <a href="${pageContext.request.contextPath}/my-applications" class="btn">
                My Applications
            </a>
        </div>
    </c:if>

</div>

</body>
</html>
