package servlet;

import dao.CartDao;
import dao.ItemDao;
import dao.UserDao;
import entity.ItemCartEntity;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import service.CartService;
import service.ItemService;
import service.UserService;

import java.io.IOException;
import java.util.List;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {
    UserService userService;
    ItemService itemService;
    CartService cartService;

    @Override
    public void init(){
        this.userService = new UserService(new UserDao());
        this.itemService = new ItemService(new ItemDao());
        this.cartService = new CartService(new CartDao());
    }
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException{
        HttpSession session = request.getSession();
        long userId = (long)session.getAttribute("user");
        List<ItemCartEntity> cart = this.cartService.getCart(userId);
        int total = 0;
        for (ItemCartEntity itemCart : cart){
            total += itemCart.getCount() * itemCart.getItem().getPrice();
        }
        request.setAttribute("cart", cart);
        request.setAttribute("total", total);
        request.getRequestDispatcher("jsp/cart_page.jsp").forward(request, response);
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException{
        HttpSession session = request.getSession();
        long userId = (long)session.getAttribute("user");
        this.cartService.cleanCart(userId);
        response.sendRedirect(request.getContextPath() + "/cart");
    }
}
