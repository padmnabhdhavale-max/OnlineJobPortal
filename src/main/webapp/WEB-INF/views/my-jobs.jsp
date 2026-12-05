<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>My Jobs - Online Job Portal</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<nav class="navbar">
    <h2>Online Job Portal</h2>
    <div>
        <a href="${pageContext.request.contextPath}/">Home</a>
        <a href="${pageContext.request.contextPath}/dashboard">Dashboard</a>
        <a href="${pageContext.request.contextPath}/received-applications">Applicants</a>
        <a href="${pageContext.request.contextPath}/logout">Logout</a>
    </div>
</nav>

<div class="container">

    <h1>My Posted Jobs</h1>

    <a href="${pageContext.request.contextPath}/jobs/new" class="btn">Post New Job</a>

    <div class="job-grid">
        <c:forEach var="job" items="${jobs}">
            <div class="job-card">
                <h2><c:out value="${job.title}"/></h2>
                <p>Company: <c:out value="${job.company}"/></p>
                <p>Location: <c:out value="${job.location}"/></p>
                <p>Salary: <c:out value="${job.salary}"/></p>

                <a href="${pageContext.request.contextPath}/jobs/${job.id}"
                   class="btn">View Details</a>
            </div>
        </c:forEach>
    </div>

    <c:if test="${empty jobs}">
        <p style="margin-top: 20px;">No jobs posted yet.</p>
    </c:if>

</div>

</body>
</html>
