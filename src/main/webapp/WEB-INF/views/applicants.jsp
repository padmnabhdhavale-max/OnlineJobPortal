<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Received Applications</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<nav class="navbar">
    <h2>Online Job Portal</h2>
    <div>
        <a href="${pageContext.request.contextPath}/">Home</a>
        <a href="${pageContext.request.contextPath}/dashboard">Dashboard</a>
        <a href="${pageContext.request.contextPath}/my-jobs">My Jobs</a>
        <a href="${pageContext.request.contextPath}/jobs/new">Post Job</a>
        <a href="${pageContext.request.contextPath}/logout">Logout</a>
    </div>
</nav>

<section class="container">

    <div class="results-header">
        <h1>Received Applications</h1>
        <span class="results-count">Showing ${applications.size()} application(s)</span>
    </div>

    <c:forEach var="application" items="${applications}">

        <div class="job-card">

            <div class="job-card-header">
                <div>
                    <h2><c:out value="${application.job.title}"/></h2>
                    <p class="company-subtitle"><c:out value="${application.job.company}"/></p>
                </div>
                <span class="status-badge ${application.status == 'Accepted' ? 'status-accepted' : (application.status == 'Rejected' ? 'status-rejected' : 'status-pending')}">
                    <c:out value="${application.status}"/>
                </span>
            </div>

            <div class="job-meta">
                <p><strong>Company:</strong> <c:out value="${application.job.company}"/></p>
                <p><strong>Applicant Name:</strong> <c:out value="${application.applicant.name}"/></p>
                <p><strong>Applicant Email:</strong> <c:out value="${application.applicant.email}"/></p>
                <p><strong>Applied Date:</strong> <c:out value="${application.formattedAppliedAt}"/></p>
                <p><strong>Application Status:</strong> <c:out value="${application.status}"/></p>
            </div>

            <div class="card-actions">
                <form action="${pageContext.request.contextPath}/application/update/${application.id}"
                      method="post">
                    <input type="hidden" name="status" value="Accepted">
                    <button type="submit" class="btn btn-accept">
                        Accept
                    </button>
                </form>

                <form action="${pageContext.request.contextPath}/application/update/${application.id}"
                      method="post">
                    <input type="hidden" name="status" value="Rejected">
                    <button type="submit" class="btn btn-reject">
                        Reject
                    </button>
                </form>
            </div>

        </div>

    </c:forEach>

    <c:if test="${empty applications}">
        <p>No applications received yet.</p>
    </c:if>

</section>

</body>
</html>
