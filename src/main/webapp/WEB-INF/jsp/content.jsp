<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<html>
<head>
    <title>Title</title>
</head>
<body>
    <div>
        <span> CONTENT RUSSIAN</span>
        <p>Size: ${fn:length(flights)}</p>
        <p>Description: ${requestScope.flights.get(0).description()}</p>
        <p>Id: ${requestScope.flights[1].id()}</p>
        <p>JSESSIONID: ${cookie.get("JSESSIONID")}</p>
        <p>PARAM id: ${param.id}</p>
        <p>HEADER id: ${header["cookie"]}</p>
        <p>NOT EMPTY: ${not empty flights}</p>
    </div>
</body>
</html>