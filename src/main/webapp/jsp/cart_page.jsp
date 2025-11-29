<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
    <head>
        <title> Корзина </title>
    </head>
    <body>
        <c:forEach var="item" items="${cart}">
            <div onclick="window.location.href='item_details?id=${item.item.id}'">
                <p>${item.item.price} руб </p>
                <p>${item.item.name}: ${item.count} шт.</p>
                <img style="width:60px" src="${pageContext.request.contextPath}/img/${item.item.id}.jpg">
            </div>
        </c:forEach>
        <div>
            <c:if test="${total > 0}">
                <p> Сумма к оплате: ${total} руб</p>
                <form action="${pageContext.request.contextPath}/cart" method="post">
                    <button type="submit">Оплатить</button>
                </form>
            </c:if>
            <c:if test="${total == 0}">
                <p> Корзина пуста </p>
                <p> <a href="${pageContext.request.contextPath}/items"> К покупкам </a> </p>
            </c:if>
        </div>
    </body>
</html>