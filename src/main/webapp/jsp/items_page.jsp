<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<html>
    <head>
        <title> Товары </title>
    </head>
    <body>
        <jsp:include page="/jsp/header.jsp"/>
        <form method="post" action="${pageContext.request.contextPath}/items">
            <c:forEach var="tag" items="${tags}">
                <c:choose>
                    <c:when test="${fn:contains(selected_tags, tag.id)}">
                        <input type="checkbox" name="checkbox_tags" id="${tag.id}" value="${tag.id}" checked="checked">
                    </c:when>
                    <c:otherwise>
                        <input type="checkbox" name="checkbox_tags" id="${tag.id}" value="${tag.id}">
                    </c:otherwise>
                </c:choose>
                <label for="${tag.id}"> ${tag.name} </label><br>
            </c:forEach>
            <br>
            <input type="submit" value="Применить фильтр">
        </form>

        <c:forEach var="item" items="${items}">
            <div onclick="window.location.href='item_details?id=${item.id}'">
                <h3>${item.name}</h3>
                <img style="width:150px;" src="${pageContext.request.contextPath}/img/${item.id}.jpg">
            </div>
        </c:forEach>

        <c:if test="${currentPage != 1}">
            <a href="${pageContext.request.contextPath}/items?page=${currentPage - 1}"> ← </a>
        </c:if>
        <c:if test="${currentPage < noOfPages}">
            <a href="${pageContext.request.contextPath}/items?page=${currentPage + 1}"> → </a>
        </c:if>
    </body>
</html>