<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<html>
<head>
    <title>Bought Tickets</title>
</head>
<body>
    <%@ include file="header.jsp"%>
    <h1>Bought Tickets for Flight</h1>
    <ul>
        <c:if test="${not empty requestScope.tickets}">
            <c:forEach var="ticket" items="${requestScope.tickets}">
                <li>${fn:toLowerCase(ticket.seatNo())}</li>
            </c:forEach>
        </c:if>
    </ul>
</body>
</html>