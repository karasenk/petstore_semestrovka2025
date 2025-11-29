<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
    <head>
        <title> ${item.name} </title>
    </head>
    <body>
        <jsp:include page="/jsp/header.jsp"/>
        <div>
            <form action="${pageContext.request.contextPath}/item_details?id=${item.id}" method="post">
                <c:choose>
                    <c:when test="${count >= 1}">
                        <button type="submit" name="action" value="+">+</button>
                        <button type="submit" name="action" value="-">-</button>
                    </c:when>
                    <c:otherwise>
                        <button type="submit" name="action" value="add">В корзину</button>
                    </c:otherwise>
                </c:choose>
            </form>
            <h3> ${item.name} </h3>
            <p> ${item.price} руб </p>
            <img style="width:300px;" src="${pageContext.request.contextPath}/img/${item.id}.jpg" alt="${item.name}">
            <p> ${item.description} </p>
            <p>
                <c:forEach var="tag" items="${tags}">
                    ${tag.name} &ensp; &#128062; &ensp;
                </c:forEach>
            </p>
        </div>
    </body>
</html>