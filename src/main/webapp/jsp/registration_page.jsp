<%@ page contentType="text/html; charset=UTF-8" %>
<html lang="ru">
<head>
    <meta charset="UTF-8" lang="ru">
    <title>&#128007; Регистрация &#128007;</title>
</head>
<body>
<a href="${pageContext.request.contextPath}/login"> Вход </a>
<form method="post" action="/registration">
    <p>
        <input type="email" name="email" id="email" placeholder="почта">
    </p>
    <p>
        <input type="password" name="password1" id="password1" placeholder="Пароль">
    </p>
    <p>
        <input type="password" name="password2" id="password2" placeholder="Повторите пароль">
    </p>
    <p>
        <input type="submit" placeholder="Зарегистрироваться">
    </p>
</form>
</body>
</html>