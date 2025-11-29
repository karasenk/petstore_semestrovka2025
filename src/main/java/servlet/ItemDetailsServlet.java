package servlet;

import dao.CartDao;
import dao.ItemDao;
import dao.TagDao;
import entity.ItemEntity;
import entity.TagEntity;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import service.CartService;
import service.ItemService;
import service.TagService;

import java.io.IOException;
import java.util.List;

@WebServlet("/item_details")
public class ItemDetailsServlet extends HttpServlet {
    private ItemService itemService;
    private TagService tagService;
    private CartService cartService;

    @Override
    public void init(){
        this.itemService = new ItemService(new ItemDao());
        this.tagService = new TagService(new TagDao());
        this.cartService = new CartService(new CartDao());
    }
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        long id = Long.parseLong(request.getParameter("id"));
        ItemEntity item = itemService.getItem(id);
        List<TagEntity> tags = tagService.getItemTags(item.getId());
        HttpSession session = request.getSession();
        long userId = (long)session.getAttribute("user");
        int count = this.cartService.getCount(userId, item.getId());

        request.setAttribute("count", count);
        request.setAttribute("item", item);
        request.setAttribute("tags", tags);
        request.getRequestDispatcher("jsp/item_details_page.jsp").forward(request, response);
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        long userId = (long)session.getAttribute("user");
        long itemId = Long.parseLong(request.getParameter("id"));
        String action = request.getParameter("action");
        if (action.equals("-")){
            this.cartService.removeItem(userId, itemId);
        }
        else {
            this.cartService.addItem(userId, itemId);
        }
        response.sendRedirect(request.getContextPath() + "/item_details?id=" + itemId);
    }
}
