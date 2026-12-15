
<!DOCTYPE html>
<html>
<head>
    <title>Academy Student Registration</title>
</head>
<body>

    <h2>Student Registration Form</h2>

    <form action="register" method="post">

        <label>Full Name:</label>
        <input type="text" name="fullName" required>
        <br><br>

        <label>Email:</label>
        <input type="email" name="email" required>
        <br><br>

        <label>Age:</label>
        <input type="number" name="age" required>
        <br><br>
        <label>Course:</label>
        <select name="course" required>
            <option value="">Select Course</option>
            <option value="Java">Java</option>
            <option value="Python">Python</option>
            <option value="Cyber Security">Cyber Security</option>
            <option value="Web Development">Web Development</option>
        </select>
        <br><br>

        <button type="submit">Register Student</button>

    </form>
</body>
</html>
