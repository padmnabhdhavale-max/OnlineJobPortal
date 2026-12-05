<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Online Job Portal</title>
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
                <c:if test="${sessionScope.loggedUser.role == 'EMPLOYER'}">
                    <a href="${pageContext.request.contextPath}/jobs/new">Post Job</a>
                    <a href="${pageContext.request.contextPath}/received-applications">Applicants</a>
                </c:if>
                <c:if test="${sessionScope.loggedUser.role == 'JOB_SEEKER'}">
                    <a href="${pageContext.request.contextPath}/my-applications">My Applications</a>
                </c:if>
                <a href="${pageContext.request.contextPath}/logout">Logout</a>
            </c:when>
            <c:otherwise>
                <a href="${pageContext.request.contextPath}/login">Login</a>
                <a href="${pageContext.request.contextPath}/register">Register</a>
            </c:otherwise>
        </c:choose>
    </div>
</nav>

<section class="hero">
    <h1>Find Your Dream Job Today!</h1>
    <p>Discover opportunities and build your career.</p>
    <a href="${pageContext.request.contextPath}/jobs" class="btn">
        Explore Jobs
    </a>
</section>

<section class="container">
    <h2>Latest Job Opportunities</h2>

    <div class="job-grid">
        <c:forEach var="job" items="${jobs}">
            <div class="job-card">
                <h3><c:out value="${job.title}"/></h3>
                <p>Company: <c:out value="${job.company}"/></p>
                <p>Location: <c:out value="${job.location}"/></p>
                <p>Salary: <c:out value="${job.salary}"/></p>

                <a href="${pageContext.request.contextPath}/jobs/${job.id}"
                   class="btn">View Details</a>
            </div>
        </c:forEach>
    </div>

    <c:if test="${empty jobs}">
        <p>No jobs available currently.</p>
    </c:if>
</section>

<footer>
    <p>© 2026 Online Job Portal. All Rights Reserved.</p>
</footer>

</body>
</html>
