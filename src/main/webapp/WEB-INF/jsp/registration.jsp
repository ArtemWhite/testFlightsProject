<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>Registration</title>
</head>
<body>
    <form action="/registration" method="post">
        <label for="name">Name:
            <input type="text" name="name" id="name">
        </label>
        <br/>

        <label for="birthday">Birthday:
            <input type="date" name="birthday" id="birthday">
        </label>
        <br/>

        <label for="email">Email:
            <input type="text" name="email" id="email">
        </label>
        <br/>

        <label for="pwd">Password:
            <input type="password" name="pwd" id="pwd">
        </label>
        <br/>

        <label for="role">Role:
            <select name="role" id="role">
                <c:forEach var="role" items="${requestScope.roles}">
                    <option value="${role}">${role}</option>
                </c:forEach>
            </select>
        </label>
        <br/>

        <label>Gender:
            <c:forEach var="gender" items="${requestScope.gender}">
                <input type="radio" name="gender" value="${gender}"> ${gender}
            </c:forEach>
        </label>
        <br/>

        <input type="submit" value="Send">
    </form>

    <c:if test="${not empty requestScope.errors}">
        <div style="color: red">
            <c:forEach var="error" items="${requestScope.errors}">
                <span>${error.message}</span>
                <br>
            </c:forEach>
        </div>
    </c:if>
</body>
</html>