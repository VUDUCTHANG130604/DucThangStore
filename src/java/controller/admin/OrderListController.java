package controller.admin;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.Transactions;
import service.AdminService;
import service.TransactionService;
import service.impl.AdminServicesImpl;
import service.impl.TransactionServicesImpl;

public class OrderListController extends HttpServlet {

    private static final long serialVersionUID = 1L;
    TransactionService transactionService = new TransactionServicesImpl();
    AdminService adminService = new AdminServicesImpl();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("utf-8");
        String indexPage = req.getParameter("index");
        if (indexPage == null) {
            indexPage = "1";
        }
        int index = Integer.parseInt(indexPage);

        String search = req.getParameter("search"); // Lấy từ form tìm kiếm
        List<Transactions> transactionList;
        int sumProducts;

        if (search != null && !search.trim().isEmpty()) {
            transactionList = transactionService.searchByUser(search, index);
            sumProducts = transactionService.countSearch(search);
            req.setAttribute("search", search); // để giữ từ khóa trên JSP
        } else {
            transactionList = transactionService.paging(index);
            sumProducts = transactionService.getTotalTransactions();
        }

        req.setAttribute("order", transactionList);

        // tính toán paging
        int maxPage = sumProducts / 12;
        if (sumProducts % 12 != 0) maxPage++;
        int endPage = Math.min(7, maxPage);
        int beginPage = 1;
        int midPage = (endPage + beginPage) / 2;
        int sumPage = (index > midPage) ? index - midPage : 0;
        if (endPage + sumPage <= maxPage) {
            beginPage += sumPage;
            endPage += sumPage;
        } else {
            beginPage = maxPage - (endPage - 1);
            endPage = maxPage;
        }

        req.setAttribute("admin", adminService.getAll());
        req.setAttribute("beginP", beginPage);
        req.setAttribute("endP", endPage);
        req.setAttribute("maxP", endPage);
        req.setAttribute("tag", index);

        req.getRequestDispatcher("/view/admin/show-order.jsp").forward(req, resp);
    }

}
