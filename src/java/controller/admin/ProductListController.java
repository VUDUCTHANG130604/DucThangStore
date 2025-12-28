package controller.admin;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.Product;
import service.ProductService;
import service.impl.ProductServiceImpl;

public class ProductListController extends HttpServlet {

    private static final long serialVersionUID = 1L;

    ProductService productService = new ProductServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        // --- LẤY KEYWORD TÌM KIẾM ---
        String search = req.getParameter("search");

        // Nếu có từ khóa tìm kiếm → trả danh sách tìm kiếm, KHÔNG phân trang
        if (search != null && !search.trim().isEmpty()) {

            List<Product> productList = productService.searchByName(search.trim());
            req.setAttribute("productlist", productList);

            // Reset phân trang khi tìm kiếm
            req.setAttribute("tag", 1);
            req.setAttribute("beginP", 1);
            req.setAttribute("endP", 1);
            req.setAttribute("maxP", 1);

            req.getRequestDispatcher("/view/admin/show-product.jsp").forward(req, resp);
            return;
        }

        // --- NẾU KHÔNG TÌM KIẾM → CHẠY PHÂN TRANG BÌNH THƯỜNG ---
        String indexPage = req.getParameter("index");
        if (indexPage == null) {
            indexPage = "1";
        }

        int index = Integer.parseInt(indexPage);
        int sumProducts = productService.getTotalProduct();

        // Lấy danh sách phân trang
        List<Product> productList = productService.pagingpProducts(index);
        req.setAttribute("productlist", productList);

        // Tính tổng số trang
        int maxPage = sumProducts / 12;
        if (sumProducts % 12 != 0) {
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
        req.setAttribute("maxP", endPage);
        req.setAttribute("tag", index);

        RequestDispatcher dispatcher = req.getRequestDispatcher("/view/admin/show-product.jsp");
        dispatcher.forward(req, resp);
    }
}
