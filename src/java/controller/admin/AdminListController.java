package controller.admin;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.util.List;
import model.Admin;
import model.Catalog;
import service.AdminService;
import service.impl.AdminServicesImpl;

/**
 * Servlet implementation class CategoryListController
 */
public class AdminListController extends HttpServlet {

    /**
     *
     */
    private static final long serialVersionUID = 1L;
    AdminService adminService = new AdminServicesImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String search = req.getParameter("search"); // Lấy từ khóa nhập vào
        String indexPage = req.getParameter("index");

        if (indexPage == null) {
            indexPage = "1";
        }

        int index = Integer.parseInt(indexPage);
        List<Admin> adminList;

        // ==== NẾU CÓ TỪ KHOÁ TÌM KIẾM ====
        if (search != null && !search.trim().isEmpty()) {
            adminList = adminService.search(search);   // gọi service tìm kiếm
            req.setAttribute("adminlist", adminList);

            // Không phân trang khi tìm kiếm
            req.setAttribute("beginP", 1);
            req.setAttribute("endP", 1);
            req.setAttribute("maxP", 1);
            req.setAttribute("tag", 1);

            req.setAttribute("search", search); // giữ lại từ khóa khi load lại trang
        } 
        // ==== KHÔNG TÌM KIẾM → PHÂN TRANG ====
        else {
            int total = adminService.getToltal();
            adminList = adminService.paging(index);

            req.setAttribute("adminlist", adminList);

            int maxPage = total / 12;
            if (total % 12 != 0) maxPage++;

            int endPage = Math.min(maxPage, 7);
            int beginPage = 1;

            int midPage = (endPage + beginPage) / 2;
            int move = (index > midPage) ? (index - midPage) : 0;

            if (endPage + move <= maxPage) {
                beginPage += move;
                endPage += move;
            } else {
                beginPage = maxPage - (endPage - 1);
                endPage = maxPage;
            }

            req.setAttribute("beginP", beginPage);
            req.setAttribute("endP", endPage);
            req.setAttribute("maxP", endPage);
            req.setAttribute("tag", index);
        }

        RequestDispatcher dispatcher = req.getRequestDispatcher("/view/admin/admin.jsp");
        dispatcher.forward(req, resp);
    }

}