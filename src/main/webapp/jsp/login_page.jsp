<%@ taglib uri = "http://java.sun.com/jsp/jstl/core" prefix = "c" %>
<html lang="ru">
<head>
    <meta charset="UTF-8" lang="ru">
    <title>&#128007; Вход &#128007;</title>
</head>
<body>
<a href="/registration"> Регистрация </a>
<form method="post" action="/login">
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