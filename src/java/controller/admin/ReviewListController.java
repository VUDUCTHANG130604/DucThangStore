package controller.admin;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.Review;
import service.ReviewService;
import service.impl.ReviewServicesImpl;

public class ReviewListController extends HttpServlet {

    private static final long serialVersionUID = 1L;
    ReviewService reviewService = new ReviewServicesImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String indexPage = req.getParameter("index");
        if (indexPage == null) {
            indexPage = "1";
        }
        int index = Integer.parseInt(indexPage);

        // Lấy từ khóa tìm kiếm từ form
        String search = req.getParameter("search");

        List<Review> reviewList;
        int sumReviews;

        if (search != null && !search.trim().isEmpty()) {
            // Nếu có tìm kiếm, gọi phương thức search
            reviewList = reviewService.search(search, index);
            sumReviews = reviewService.getTotalSearch(search);
        } else {
            // Nếu không tìm kiếm, lấy tất cả bình thường
            reviewList = reviewService.paging(index);
            sumReviews = reviewService.getToltal();
        }

        req.setAttribute("reviewlist", reviewList);
        req.setAttribute("search", search); // để giữ giá trị input khi reload

        // Phân trang
        int maxPage = sumReviews / 12;
        if (sumReviews % 12 != 0) {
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

        RequestDispatcher dispatcher = req.getRequestDispatcher("/view/admin/show-review.jsp");
        dispatcher.forward(req, resp);
    }
}
