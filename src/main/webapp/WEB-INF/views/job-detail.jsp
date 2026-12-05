<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Job Details - Online Job Portal</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<nav class="navbar">
    <h2>Online Job Portal</h2>
    <div>
        <a href="${pageContext.request.contextPath}/">Home</a>
        <a href="${pageContext.request.contextPath}/jobs">Find Jobs</a>
        <c:choose>
            <c:when test="${not empty sessionScope.loggedUser}">
                <a href="${pageContext.request.contextPath}/dashboard">Dashboard</a>
                <a href="${pageContext.request.contextPath}/logout">Logout</a>
            </c:when>
            <c:otherwise>
                <a href="${pageContext.request.contextPath}/login">Login</a>
            </c:otherwise>
        </c:choose>
    </div>
</nav>

<div class="container">

    <div class="job-card">

        <h1><c:out value="${job.title}"/></h1>

        <h3><c:out value="${job.company}"/></h3>

        <p>Location: <c:out value="${job.location}"/></p>

        <p>Salary: <c:out value="${job.salary}"/></p>

        <p>Job Type: <c:out value="${job.jobType}"/></p>

        <h3>Description</h3>

        <p><c:out value="${job.description}"/></p>

        <c:if test="${param.alreadyApplied != null}">
            <p class="error">You have already applied for this job.</p>
        </c:if>

        <c:if test="${empty sessionScope.loggedUser or sessionScope.loggedUser.role == 'JOB_SEEKER'}">
            <form action="${pageContext.request.contextPath}/apply/${job.id}"
                  method="post">
                <button type="submit" class="btn">
                    Apply Now
                </button>
            </form>
        </c:if>

    </div>

    <a href="${pageContext.request.contextPath}/jobs" class="btn">Back to Jobs</a>

</div>

</body>
</html>
