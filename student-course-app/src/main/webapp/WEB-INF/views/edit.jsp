<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<body>

<h2>Edit Student</h2>

<form action="/update/${student.id}" method="post">
    Name: <input type="text" name="name" value="${student.name}"/>
    <button type="submit">Update</button>
</form>

</body>
</html>