<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
    <head>
        <title> Товары </title>
    </head>
    <body>
        <table border="1" cellpadding="5" cellspacing="5">
            <c:forEach var="item" items="${items}">
                <tr>
                    <td>
                        <h3>${2 + 2}</h3>
                    </td>
                    <img src="img/${item.getId()}.jpg">
                </tr>
            </c:forEach>
        </table>
            <c:if test="${currentPage != 1}">
                <td><a href="items.do?page=${currentPage - 1}"> ← </a></td>
            </c:if>
            <c:if test="${currentPage lt noOfPages}">
                <td><a href="items.do?page=${currentPage + 1}"> → </a></td>
            </c:if>
    </body>
</html>