
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Student Directory</title>
</head>
<body>

<h2>Registered Students</h2>

<a href="register.jsp">Register New Student</a>

<br><br>

<form action="${pageContext.request.contextPath}/students" method="GET">
    <input type="text"
           name="keyword"
           placeholder="Search by name or course"
           value="${param.keyword}">
    <button type="submit">Search</button>
</form>

<br>

<table border="1" cellpadding="10">
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Email</th>
        <th>Age</th>
        <th>Course</th>
    </tr>

    <c:forEach var="s" items="${students}">
        <tr>
            <td><c:out value="${s.studentId}"/></td>
            <td><c:out value="${s.fullName}"/></td>
            <td><c:out value="${s.email}"/></td>
            <td><c:out value="${s.age}"/></td>
            <td><c:out value="${s.course}"/></td>
        </tr>
    </c:forEach>

    <c:if test="${empty students}">
        <tr>
            <td colspan="5">No students found.</td>
        </tr>
    </c:if>
</table>

</body>
</html>
