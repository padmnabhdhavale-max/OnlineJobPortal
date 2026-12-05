<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <title>Post a Job</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<nav class="navbar">
    <h2>Online Job Portal</h2>
    <div>
        <a href="${pageContext.request.contextPath}/">Home</a>
        <a href="${pageContext.request.contextPath}/dashboard">Dashboard</a>
        <a href="${pageContext.request.contextPath}/my-jobs">My Jobs</a>
        <a href="${pageContext.request.contextPath}/logout">Logout</a>
    </div>
</nav>

<div class="auth-container">

    <h2>Post a New Job</h2>

    <form action="${pageContext.request.contextPath}/jobs/save"
          method="post">

        <label>Job Title</label>
        <input type="text" name="title"
               placeholder="Enter job title" required>

        <label>Company Name</label>
        <input type="text" name="company"
               placeholder="Enter company name" required>

        <label>Location</label>
        <input type="text" name="location"
               placeholder="Enter location" required>

        <label>Salary</label>
        <input type="text" name="salary"
               placeholder="Enter salary">

        <label>Job Type</label>
        <select name="jobType" required>
            <option value="Full Time">Full Time</option>
            <option value="Part Time">Part Time</option>
            <option value="Internship">Internship</option>
            <option value="Remote">Remote</option>
        </select>

        <label>Job Description</label>
        <textarea name="description"
                  rows="5"
                  placeholder="Enter job description"
                  required></textarea>

        <button type="submit" class="btn">
            Publish Job
        </button>

    </form>

    <p>
        <a href="${pageContext.request.contextPath}/dashboard">
            Back to Dashboard
        </a>
    </p>

</div>

</body>
</html>
