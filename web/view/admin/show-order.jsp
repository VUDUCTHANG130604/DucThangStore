<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
    response.setHeader("Cache-control", "no-cache, no-store, must-revalidate");
    response.setHeader("Pragma", "no-cache");
    response.setHeader("Expires", "0");

    if (session.getAttribute("admin-username") == null) {
        response.sendRedirect(request.getContextPath() + "/admin/login");
    }
%>

<!-- Start header section -->
<jsp:include page="./header/header.jsp" flush="true" />

<div class="content-wrapper">
    <div class="container-fluid">

        <!-- FORM TÌM KIẾM -->
        <form action="${pageContext.request.contextPath}/admin/order/list" 
              method="get" 
              class="form-inline mb-3">

            <input type="text"
                   name="search"
                   value="${param.search}"
                   class="form-control mr-2"
                   placeholder="Tìm theo tài khoản đặt hàng..."
                   style="width:250px;" />

            <button type="submit" class="btn btn-success">Tìm kiếm</button>

            <a href="${pageContext.request.contextPath}/admin/order/list" 
               class="btn btn-secondary ml-2">Reset</a>
        </form>

        <div class="row">
            <div class="col-lg-12">

                <div class="card">
                    <div class="card-body">
                        <h5 class="card-title">Danh sách đơn hàng</h5>

                        <div class="table-responsive">
                            <table class="table table-striped">
                                <thead>
                                <tr>
                                    <th>#</th>
                                    <th>Tài khoản đặt hàng</th>
                                    <th>Địa chỉ</th>
                                    <th>Tổng tiền</th>
                                    <th>Thanh toán</th>
                                    <th>Trạng thái</th>
                                    <th>Người bán</th>
                                    <th>Hành động</th>
                                </tr>
                                </thead>

                                <tbody>
                                <c:forEach items="${order}" var="order">
                                    <tr>
                                        <td>${order.id}</td>
                                        <td>${order.user_session}</td>
                                        <td>${order.address}</td>
                                        <td>${order.amount} VNĐ</td>

                                        <td>
                                            <c:choose>
                                                <c:when test="${order.payment == 0}">
                                                    COD
                                                </c:when>
                                                <c:otherwise>
                                                    Thẻ nội địa ATM
                                                </c:otherwise>
                                            </c:choose>
                                        </td>

                                        <td>${order.status}</td>

                                        <td>
                                            <c:choose>
                                                <c:when test="${order.admin_id == 0}">
                                                    NULL
                                                </c:when>
                                                <c:otherwise>
                                                    <c:forEach items="${admin}" var="a">
                                                        <c:if test="${a.id == order.admin_id}">
                                                            ${a.username}
                                                        </c:if>
                                                    </c:forEach>
                                                </c:otherwise>
                                            </c:choose>
                                        </td>

                                        <td>
                                            <c:choose>
                                                <c:when test="${order.status == 'Đã hủy'}">
                                                    <a class="btn btn-danger"
                                                       href="${pageContext.request.contextPath}/admin/order/delete?id=${order.id}">
                                                        Xóa
                                                    </a>
                                                    <a class="btn btn-info"
                                                       href="${pageContext.request.contextPath}/admin/order/edit?id=${order.id}">
                                                        Thông tin
                                                    </a>
                                                </c:when>
                                                <c:otherwise>
                                                    <c:if test="${order.confirm == false}">
                                                        <a class="btn btn-danger"
                                                           href="${pageContext.request.contextPath}/admin/order/delete?id=${order.id}">
                                                            Xóa
                                                        </a>
                                                        <a class="btn btn-success"
                                                           href="${pageContext.request.contextPath}/admin/order/confirm?id=${order.id}">
                                                            Duyệt đơn
                                                        </a>
                                                    </c:if>

                                                    <c:if test="${order.confirm == true}">
                                                        <a class="btn btn-danger"
                                                           href="${pageContext.request.contextPath}/admin/order/delete?id=${order.id}">
                                                            Xóa
                                                        </a>
                                                        <a class="btn btn-success"
                                                           href="${pageContext.request.contextPath}/admin/order/edit?id=${order.id}">
                                                            Sửa
                                                        </a>
                                                    </c:if>
                                                </c:otherwise>
                                            </c:choose>
                                        </td>
                                    </tr>
                                </c:forEach>
                                </tbody>
                            </table>

                            <!-- PAGINATION -->
                            <div class="pagination" style="display:flex; justify-content:center;">

                                <c:if test="${tag > 1}">
                                    <a href="${pageContext.request.contextPath}/admin/order/list?index=${tag-1}&search=${param.search}">&laquo;</a>
                                </c:if>

                                <c:forEach begin="${beginP}" end="${maxP}" var="i">
                                    <a class="${tag == i ? 'active' : ''}"
                                       href="${pageContext.request.contextPath}/admin/order/list?index=${i}&search=${param.search}">
                                        ${i}
                                    </a>
                                </c:forEach>

                                <c:if test="${tag < maxP}">
                                    <a href="${pageContext.request.contextPath}/admin/order/list?index=${tag+1}&search=${param.search}">&raquo;</a>
                                </c:if>

                            </div>

                        </div>
                    </div>
                </div>

            </div>
        </div>

    </div>
</div>

<jsp:include page="./footer/footer.jsp" flush="true" />
