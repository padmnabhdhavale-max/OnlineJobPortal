<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Available Jobs</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<nav class="navbar">
    <h2>Online Job Portal</h2>
    <div>
        <a href="${pageContext.request.contextPath}/">Home</a>
        <c:choose>
            <c:when test="${not empty sessionScope.loggedUser}">
                <a href="${pageContext.request.contextPath}/dashboard">Dashboard</a>
                <c:if test="${sessionScope.loggedUser.role == 'EMPLOYER'}">
                    <a href="${pageContext.request.contextPath}/jobs/new">Post Job</a>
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

<section class="container">

    <div class="results-header">
        <h1>Available Jobs</h1>
        <span class="results-count">Showing ${jobs.size()} job(s)</span>
    </div>

    <form class="search-bar search-bar-light" action="${pageContext.request.contextPath}/jobs" method="get">
        <input type="text" name="keyword" value="<c:out value='${keyword}'/>"
               placeholder="Search by job title, company, or location...">
        <button type="submit" class="btn">Search</button>
        <c:if test="${not empty keyword}">
            <a href="${pageContext.request.contextPath}/jobs" class="btn btn-secondary">Clear</a>
        </c:if>
    </form>

    <div class="job-grid">

        <c:forEach var="job" items="${jobs}">

            <div class="job-card">
                <div>
                    <div class="job-card-header">
                        <h2><c:out value="${job.title}"/></h2>
                        <span class="job-type-badge ${job.jobType == 'Internship' ? 'job-type-internship' : ''}">
                            <c:out value="${job.jobType}"/>
                        </span>
                    </div>

                    <div class="job-meta">
                        <p><strong>Company:</strong> <c:out value="${job.company}"/></p>
                        <p><strong>Location:</strong> <c:out value="${job.location}"/></p>
                        <p><strong>Salary:</strong> <c:out value="${job.salary}"/></p>
                    </div>

                    <p class="job-desc"><c:out value="${job.description}"/></p>
                </div>

                <div class="card-actions">
                    <a href="${pageContext.request.contextPath}/jobs/${job.id}"
                       class="btn btn-outline">View Details</a>

                    <c:if test="${empty sessionScope.loggedUser or sessionScope.loggedUser.role == 'JOB_SEEKER'}">
                        <form action="${pageContext.request.contextPath}/apply/${job.id}"
                              method="post">
                            <button type="submit" class="btn">
                                Apply Now
                            </button>
                        </form>
                    </c:if>
                </div>

            </div>

        </c:forEach>

    </div>

    <c:if test="${empty jobs}">
        <p style="margin-top: 20px;">No jobs found matching your criteria.</p>
    </c:if>

</section>

</body>
</html>
