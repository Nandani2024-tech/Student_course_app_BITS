<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<style>
    body { font-family: Arial; margin: 40px; }
    input { padding: 5px; }
    button { padding: 5px 10px; }
    li { margin: 5px 0; }
</style>

<body>

<h2>Students</h2>

<form action="/save" method="post">
    Name: <input type="text" name="name"/>

    Course:
    <select name="courseId" required>
        <option value="">-- Select Course --</option>
        <c:forEach var="c" items="${courses}">
            <option value="${c.id}">${c.title}</option>
        </c:forEach>
    </select>

    <button type="submit">Add</button>
</form>
<form action="/search" method="get">
    Search by Course:
    <input type="text" name="title" placeholder="Enter course name"/>
    <button type="submit">Search</button>
</form>

<ul>
    <c:forEach var="s" items="${students}">
        <li>
                ${s.name} -
            <c:forEach var="c" items="${s.courses}">
                ${c.title}
            </c:forEach>
            <a href="/edit/${s.id}">Edit</a>
        </li>
    </c:forEach>
</ul>

</body>
</html>