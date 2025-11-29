<%@ page contentType="text/html; charset=UTF-8" %>
<html lang="ru">
<head>
    <meta charset="UTF-8" lang="ru">
    <title>&#128007; Вход &#128007;</title>
</head>
<body>
<a href="${pageContext.request.contextPath}/registration"> Регистрация </a>
<form method="post" action="${pageContext.request.contextPath}/login">
    <p>
        <input type="text" name="email" id="email" placeholder="Email">
    </p>
    <p>
        <input type="password" name="password" id="password" placeholder="Пароль">
    </p>
    <p>
        <input type="submit" placeholder="Войти">
    </p>
</form>
</body>
</html>