package controller.admin;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.Boardnew;
import service.AdminService;
import service.BoardnewService;
import service.impl.AdminServicesImpl;
import service.impl.BoardnewServicesImpl;

/**
 * Servlet implementation class CategoryListController
 */
//@WebServlet(urlPatterns = { "/admin/new/list" })
public class BoardnewListController extends HttpServlet {

    /**
     *
     */
    private static final long serialVersionUID = 1L;
    BoardnewService newService = new BoardnewServicesImpl();
    AdminService adminService = new AdminServicesImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("utf-8");

        String indexPage = req.getParameter("index");
        if (indexPage == null) {
            indexPage = "1";
        }
        int index = Integer.parseInt(indexPage);

        String keyword = req.getParameter("search"); // <-- Lấy từ khóa tìm kiếm

        List<Boardnew> boardnewList;
        int sumProducts;

        if (keyword != null && !keyword.trim().isEmpty()) {
            // Nếu có tìm kiếm
            boardnewList = newService.searchBoardnew(keyword, index);
            sumProducts = newService.countSearchBoardnew(keyword);
        } else {
            // Không tìm kiếm
            boardnewList = newService.pagingBoardnew(index);
            sumProducts = newService.getTotalBoardnew();
        }

        req.setAttribute("adminlist", adminService.getAll());
        req.setAttribute("boardnewlist", boardnewList);
        req.setAttribute("search", keyword); // Để giữ giá trị input khi phân trang

        // Phần tính phân trang như cũ
        int maxPage = sumProducts / 12;
        if (sumProducts % 12 != 0) {
            maxPage++;
        }
        int endPage = maxPage > 7 ? 7 : maxPage;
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
            beginPage = maxPage - (endPage - 1);
            endPage = maxPage;
        }

        req.setAttribute("beginP", beginPage);
        req.setAttribute("endP", endPage);
        req.setAttribute("maxP", endPage);
        req.setAttribute("tag", index);

        RequestDispatcher dispatcher = req.getRequestDispatcher("/view/admin/show-new.jsp");
        dispatcher.forward(req, resp);
    }

}
