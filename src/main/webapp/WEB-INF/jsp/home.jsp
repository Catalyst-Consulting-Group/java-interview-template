<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<body>
<h2>Mid-level Interview</h2>
<ul>
    <c:forEach var="msg" items="${welcomeMessages}">
        <li>${msg.id} -- ${msg.message}</li>
    </c:forEach>
</ul>
</body>
</html>