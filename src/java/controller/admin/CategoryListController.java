package controller.admin;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.Catalog;
import service.CategoryService;
import service.impl.CategoryServicesImpl;

public class CategoryListController extends HttpServlet {

    private static final long serialVersionUID = 1L;
    CategoryService cateService = new CategoryServicesImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String indexPage = req.getParameter("index");
        if (indexPage == null) {
            indexPage = "1";
        }
        int index = Integer.parseInt(indexPage);

        // Lấy từ khóa tìm kiếm
        String search = req.getParameter("search");

        List<Catalog> cateList;
        int sumProducts;

        if (search != null && !search.trim().isEmpty()) {
            cateList = cateService.searchByName(search, index);
            sumProducts = cateService.countSearch(search);
        } else {
            cateList = cateService.paging(index);
            sumProducts = cateService.getToltal();
        }

        req.setAttribute("catelist", cateList);
        req.setAttribute("search", search);

        // Phân trang
        int maxPage = sumProducts / 12;
        if (sumProducts % 12 != 0) {
            maxPage++;
        }

        int endPage = Math.min(maxPage, 7);
        int beginPage = 1;
        int midPage = (endPage + beginPage) / 2;
        int sumPage = 0;
        if (index > midPage) {
            sumPage = index - midPage;
        }
        int check = endPage + sumPage;
        if (check <= maxPage) {
            beginPage += sumPage;
            endPage += sumPage;
        } else {
            beginPage = Math.max(1, maxPage - (endPage - 1));
            endPage = maxPage;
        }

        req.setAttribute("beginP", beginPage);
        req.setAttribute("endP", endPage);
        req.setAttribute("maxP", endPage);
        req.setAttribute("tag", index);

        RequestDispatcher dispatcher = req.getRequestDispatcher("/view/admin/show-cate.jsp");
        dispatcher.forward(req, resp);
    }
}
