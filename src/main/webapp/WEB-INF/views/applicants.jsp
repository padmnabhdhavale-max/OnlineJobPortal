<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Received Applications</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<nav class="navbar">
    <h2>Online Job Portal</h2>
    <div>
        <a href="${pageContext.request.contextPath}/">Home</a>
        <a href="${pageContext.request.contextPath}/dashboard">Dashboard</a>
        <a href="${pageContext.request.contextPath}/jobs/new">Post Job</a>
        <a href="${pageContext.request.contextPath}/logout">Logout</a>
    </div>
</nav>

<section class="container">

    <h1>Received Applications</h1>

    <c:forEach var="application" items="${applications}">

        <div class="job-card">

            <h2>
                <c:out value="${application.job.title}"/>
            </h2>

            <p>
                Applicant Name:
                <c:out value="${application.applicant.name}"/>
            </p>

            <p>
                Applicant Email:
                <c:out value="${application.applicant.email}"/>
            </p>

            <p>
                Current Status:
                <strong>
                    <c:out value="${application.status}"/>
                </strong>
            </p>

            <form
                action="${pageContext.request.contextPath}/application/update/${application.id}"
                method="post">

                <label>Update Application Status</label>

                <select name="status">
                    <option value="Pending" ${application.status == 'Pending' ? 'selected' : ''}>Pending</option>
                    <option value="Accepted" ${application.status == 'Accepted' ? 'selected' : ''}>Accepted</option>
                    <option value="Rejected" ${application.status == 'Rejected' ? 'selected' : ''}>Rejected</option>
                </select>

                <button type="submit" class="btn">
                    Update Status
                </button>

            </form>

        </div>

    </c:forEach>

    <c:if test="${empty applications}">
        <p>No applications received yet.</p>
    </c:if>

</section>

</body>
</html>
