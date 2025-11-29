package servlet;

import dao.UserDao;
import service.UserService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/registration")
public class RegistationServlet extends HttpServlet {
    private UserService userService;

    public void init() {
        this.userService = new UserService(new UserDao());
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher(req.getContextPath() + "html/registration_page.html").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String email = req.getParameter("email");
        String password1 = req.getParameter("password1");
        String password2 = req.getParameter("password2");
        if (email == null || email.trim().isBlank()){
            resp.sendRedirect(req.getContextPath()+ "/registration?error=Email is required");
            return;
        }
        if (password1 == null || password1.isEmpty()
                || password2 == null || password2.isEmpty()) {
            resp.sendRedirect(req.getContextPath()+ "/registration?error=password is required");
            return;
        }
        password1 = password1.trim();
        password2 = password2.trim();
        if (!password1.equals(password2)){
            resp.sendRedirect(req.getContextPath() + "/registration?error=Passwords don't match");
            return;
        }
        if (password1.length() < 8){
            resp.sendRedirect(req.getContextPath() + "/registration?error=Too simple password");
            return;
        }
        email = email.trim();
        if (userService.isEmailTaken(email)){
            resp.sendRedirect(req.getContextPath() + "/registration?error=This email is already taken");
        }
        else {
            boolean isOk = userService.registrateUser(email, password1);
            if (!isOk){
                resp.sendRedirect(req.getContextPath() + "/registration?error=something goes wrong..");
                return;
            }

            HttpSession session = req.getSession();
            session.setAttribute("user", userService.getUserId(email));
            resp.sendRedirect(req.getContextPath() + "/items");
        }
    }
}
