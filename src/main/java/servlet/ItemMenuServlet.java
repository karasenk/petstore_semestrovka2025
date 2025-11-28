package servlet;

import dao.ItemDao;
import entity.ItemEntity;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;


@WebServlet("/items")
public class ItemMenuServlet extends HttpServlet {
    public void doGet(HttpServletRequest request, HttpServletResponse response)  throws ServletException, IOException {
        int page = 1;
        int recordsPerPage = 5;
        if(request.getParameter("page") != null)
            page = Integer.parseInt(request.getParameter("page"));
        ItemDao itemDao = new ItemDao();
        List<ItemEntity> items = itemDao.getAll((page-1)*recordsPerPage, recordsPerPage);

        int recordsCount = itemDao.count();
        int pagesCount = (int) Math.ceil(recordsCount * 1.0 / recordsPerPage);
        request.setAttribute("items", items);
        request.setAttribute("noOfPages", pagesCount);
        request.setAttribute("currentPage", page);

        request.getRequestDispatcher("jsp/items_page.jsp").forward(request, response);
    }
}
