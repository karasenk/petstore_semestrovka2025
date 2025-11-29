package servlet;

import dao.ItemDao;
import dao.TagDao;
import entity.ItemEntity;

import entity.TagEntity;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.ItemService;
import service.TagService;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


@WebServlet("/items")
public class ItemMenuServlet extends HttpServlet {
    private ItemService itemService;
    private TagService tagService;
    private static final int RECORDS_PER_PAGE = 2;

    @Override
    public void init(){
        this.itemService = new ItemService(new ItemDao());
        this.tagService = new TagService(new TagDao());
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)  throws ServletException, IOException {
        int page;
        if(request.getParameter("page") != null)
            page = Integer.parseInt(request.getParameter("page"));
        else{
            page = 1;
        }
        List<ItemEntity> items;
        int recordsCount;
        Object objectTags = request.getAttribute("selected_tags");
        if (objectTags != null) {
            List<Long> selectedTags = (List<Long>) objectTags;
            request.setAttribute("selected_tags", selectedTags);
            items = itemService.getListWithTags((page - 1) * RECORDS_PER_PAGE, RECORDS_PER_PAGE, selectedTags);
            recordsCount = itemService.getCount(selectedTags);
        }
        else {
            items = itemService.getList((page - 1) * RECORDS_PER_PAGE, RECORDS_PER_PAGE);
            recordsCount = itemService.getCount();
        }

        int pagesCount = (int) Math.ceil(recordsCount * 1.0 / RECORDS_PER_PAGE);

        List<TagEntity> tags = tagService.getAll();
        request.setAttribute("tags", tags);
        request.setAttribute("items", items);
        request.setAttribute("noOfPages", pagesCount);
        request.setAttribute("currentPage", page);

        request.getRequestDispatcher("jsp/items_page.jsp").forward(request, response);
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)  throws ServletException, IOException {
        List<Long> tags = new ArrayList<>();
        for (String s : request.getParameterValues("checkbox_tags")){
            tags.add(Long.parseLong(s));
        }
        request.setAttribute("selected_tags", tags);
        doGet(request, response);
    }
}
