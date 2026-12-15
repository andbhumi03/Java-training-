
<%@ page import="java.util.List" %>
<%@ page import="com.academy.model.Student" %>

<!DOCTYPE html>
<html>
<head>
    <title>Student Directory</title>
</head>
<body>

<h2>Registered Students</h2>

<a href="register.jsp">Register New Student</a>

<br><br>

<table border="1" cellpadding="10">

    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Email</th>
        <th>Age</th>
        <th>Course</th>
    </tr>

    <%
        List<Student> students =
                (List<Student>) request.getAttribute("students");

        if (students != null) {
            for (Student s : students) {
    %>

    <tr>
        <td><%= s.getStudentId() %></td>
        <td><%= s.getFullName() %></td>
        <td><%= s.getEmail() %></td>
        <td><%= s.getAge() %></td>
        <td><%= s.getCourse() %></td>
    </tr>

    <%
            }
        }
    %>
</table>
</body>
</html>
