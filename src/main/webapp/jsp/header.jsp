<%@ page contentType="text/html; charset=UTF-8" %>
<header>
    <a href="${pageContext.request.contextPath}/cart"> Корзина </a>
    <a href="${pageContext.request.contextPath}/items"> Все товары </a>
    <form action="${pageContext.request.contextPath}/logout" method="post">
        <button type="submit">Выйти</button>
    </form>
</header>