<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Online Job Portal</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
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
    <p>Discover opportunities across IT, Data, Design, Marketing, and Internships.</p>

    <form class="search-bar" action="${pageContext.request.contextPath}/" method="get">
        <input type="text" name="keyword" value="<c:out value='${keyword}'/>"
               placeholder="Search by job title, company, or location...">
        <button type="submit" class="btn">Search Jobs</button>
        <c:if test="${not empty keyword}">
            <a href="${pageContext.request.contextPath}/" class="btn btn-secondary">Clear</a>
        </c:if>
    </form>
</section>

<section class="container">
    <div class="results-header">
        <h2>
            <c:choose>
                <c:when test="${not empty keyword}">
                    Search Results for "<c:out value="${keyword}"/>"
                </c:when>
                <c:otherwise>
                    Latest Job Opportunities
                </c:otherwise>
            </c:choose>
        </h2>
        <span class="results-count">Showing ${jobs.size()} job(s)</span>
    </div>

    <div class="job-grid">
        <c:forEach var="job" items="${jobs}">
            <div class="job-card">
                <div>
                    <div class="job-card-header">
                        <h3><c:out value="${job.title}"/></h3>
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
                       class="btn">View Details</a>
                </div>
            </div>
        </c:forEach>
    </div>

    <c:if test="${empty jobs}">
        <p>No matching jobs found.</p>
    </c:if>
</section>

<footer>
    <p>© 2026 Online Job Portal. All Rights Reserved.</p>
</footer>

</body>
</html>
