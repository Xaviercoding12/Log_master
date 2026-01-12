package com.logmaster.logmaster.controller;

import com.logmaster.logmaster.entity.Order;
import com.logmaster.logmaster.entity.OrderStatus;
import com.logmaster.logmaster.service.OrderService;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/orders")
public class OrderServlet extends HttpServlet {

    @EJB
    private OrderService orderService;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        // =========================
        // ORDER DETAIL
        // =========================
        if ("detail".equals(action)) {

            Long id = Long.parseLong(request.getParameter("id"));
            Order order = orderService.getOrderWithItems(id);

            request.setAttribute("order", order);
            request.getRequestDispatcher("/WEB-INF/views/orderDetail.jsp")
                    .forward(request, response);
            return;
        }

        // =========================
        // FILTER BY STATUS
        // =========================
        String statusParam = request.getParameter("status");
        List<Order> orders;

        if (statusParam != null) {
            OrderStatus status = OrderStatus.valueOf(statusParam);
            orders = orderService.getOrdersByStatus(status);
        } else {
            orders = orderService.getAllOrders();
        }

        request.setAttribute("orders", orders);
        request.getRequestDispatcher("/WEB-INF/views/orderList.jsp")
                .forward(request, response);
    }
}
