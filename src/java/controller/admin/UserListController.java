package controller.admin;

import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.util.List;
import model.User;
import service.UserService;
import service.impl.UserServicesImpl;

public class UserListController extends HttpServlet {

    private static final long serialVersionUID = 1L;
    UserService userService = new UserServicesImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // --- Lấy keyword tìm kiếm ---
        String keyword = req.getParameter("keyword");
        if (keyword == null) {
            keyword = "";
        }

        // --- Lấy chỉ số trang ---
        String indexPage = req.getParameter("index");
        if (indexPage == null) {
            indexPage = "1";
        }
        int index = Integer.parseInt(indexPage);

        // --- Nếu có keyword → tìm kiếm, không thì load toàn bộ ---
        int total;
        List<User> users;

        if (keyword.trim().length() > 0) {
            total = userService.countSearch(keyword);
            users = userService.search(keyword, index);
        } else {
            total = userService.getToltal();
            users = userService.paging(index);
        }

        req.setAttribute("userList", users);
        req.setAttribute("keyword", keyword); // để trả về input tìm kiếm

        // --- Tính phân trang ---
        int maxPage = total / 12;
        if (total % 12 != 0) {
            maxPage++;
        }

        int endPage;
        if (maxPage > 7) {
            endPage = 7;
        } else {
            endPage = maxPage;
        }

        int beginPage = 1;
        int midPage = (endPage + beginPage) / 2;
        int sumPage = 0;

        if (index > midPage) {
            sumPage = index - midPage;
        }

        int check = endPage + sumPage;

        if (check <= maxPage) {
            beginPage = beginPage + sumPage;
            endPage = endPage + sumPage;
        } else {
            beginPage = maxPage - (endPage - 1);
            endPage = maxPage;
        }

        req.setAttribute("beginP", beginPage);
        req.setAttribute("endP", endPage);
        req.setAttribute("maxP", maxPage);
        req.setAttribute("tag", index);

        // --- Forward ra JSP ---
        RequestDispatcher dispatcherUser =
                req.getRequestDispatcher("/view/admin/user.jsp");
        dispatcherUser.forward(req, resp);
    }
}
