package servlet;

import dao.UserDao;
import entity.UserEntity;
import service.UserService;
import service.UserServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Этот сервлет позволяет аутентифицировать пользователя
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private UserService userService;

    @Override
    public void init() {
        this.userService = new UserServiceImpl(new UserDao());
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher(req.getContextPath() + "jsp/login_page.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        if (email == null || email.trim().isBlank()
                || password == null || password.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/login?error=Username and password are required");
            return;
        }

        UserEntity user = userService.authenticateUser(email.trim(), password.trim());
        if (user == null) {
            resp.sendRedirect("/login?error=Wrong password or email");
        } else {
            HttpSession session = req.getSession();
            session.setAttribute("user", user);
            resp.sendRedirect("/index");
            String mew = "мяу";
            req.setAttribute("mew", mew);
        }
    }
}
