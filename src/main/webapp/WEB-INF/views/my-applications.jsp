<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>My Applications</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<nav class="navbar">
    <h2>Online Job Portal</h2>
    <div>
        <a href="${pageContext.request.contextPath}/">Home</a>
        <a href="${pageContext.request.contextPath}/jobs">Find Jobs</a>
        <a href="${pageContext.request.contextPath}/dashboard">Dashboard</a>
        <a href="${pageContext.request.contextPath}/logout">Logout</a>
    </div>
</nav>

<section class="container">

    <h1>My Job Applications</h1>

    <c:forEach var="application" items="${applications}">
        <div class="job-card" style="margin-bottom:20px;">

            <h2>
                <c:out value="${application.job.title}"/>
            </h2>

            <p>
                Company:
                <c:out value="${application.job.company}"/>
            </p>

            <p>
                Location:
                <c:out value="${application.job.location}"/>
            </p>

            <p>
                Application Status:
                <strong>
                    <c:out value="${application.status}"/>
                </strong>
            </p>

            <p>
                Applied Date:
                <c:out value="${application.appliedAt}"/>
            </p>

        </div>
    </c:forEach>

    <c:if test="${empty applications}">
        <p>You have not applied for any jobs yet.</p>
    </c:if>

</section>

</body>
</html>
