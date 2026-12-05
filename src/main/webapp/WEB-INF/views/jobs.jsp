<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Available Jobs</title>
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

    <h1>Available Jobs</h1>

    <div class="job-grid">

        <c:forEach var="job" items="${jobs}">

            <div class="job-card">

                <h2><c:out value="${job.title}"/></h2>

                <p>Company:
                    <c:out value="${job.company}"/>
                </p>

                <p>Location:
                    <c:out value="${job.location}"/>
                </p>

                <p>Salary:
                    <c:out value="${job.salary}"/>
                </p>

                <p>Job Type:
                    <c:out value="${job.jobType}"/>
                </p>

                <a href="${pageContext.request.contextPath}/jobs/${job.id}"
                   class="btn">View Details</a>

                <c:if test="${empty sessionScope.loggedUser or sessionScope.loggedUser.role == 'JOB_SEEKER'}">
                    <form action="${pageContext.request.contextPath}/apply/${job.id}"
                          method="post">
                        <button type="submit" class="btn">
                            Apply Now
                        </button>
                    </form>
                </c:if>

            </div>

        </c:forEach>

    </div>

    <c:if test="${empty jobs}">
        <p>No jobs available currently.</p>
    </c:if>

</section>

</body>
</html>
