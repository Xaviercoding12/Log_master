package com.logmaster.logmaster.service;

import com.logmaster.logmaster.dao.jpa.OrderDAO;
import com.logmaster.logmaster.dao.mongo.LogDAO;
import com.logmaster.logmaster.entity.Order;
import com.logmaster.logmaster.entity.OrderStatus;

import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import jakarta.transaction.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Stateless
public class OrderService {

    @EJB
    private OrderDAO orderDAO;

    @EJB
    private LogDAO logDAO;

    // =========================
    // CREATE ORDER
    // =========================
    @Transactional
    public void createOrder(Order order,
                            BigDecimal amount,
                            String shippingAddress) {

        order.setStatus(OrderStatus.PENDING);
        orderDAO.create(order);

        // Log MongoDB (polyglot)
        logDAO.logOrderCreation(
                order.getId(),
                order.getUser().getEmail(),
                amount,
                shippingAddress
        );
    }

    // =========================
    // CHANGE STATUS
    // =========================
    @Transactional
    public void changeOrderStatus(Long orderId,
                                  OrderStatus newStatus) {

        Order order = orderDAO.findById(orderId);
        OrderStatus oldStatus = order.getStatus();

        order.setStatus(newStatus);

        // Log MongoDB
        logDAO.logStatusChange(orderId, oldStatus, newStatus);
    }

    // =========================
    // CANCEL ORDER
    // =========================
    @Transactional
    public void cancelOrder(Long orderId, String reason) {

        Order order = orderDAO.findById(orderId);
        order.setStatus(OrderStatus.CANCELLED);

        logDAO.logOrderCancellation(orderId, reason);
    }

    // =========================
    // DELETE ORDER
    // =========================
    @Transactional
    public void deleteOrder(Long orderId) {

        Order order = orderDAO.findById(orderId);

        // suppression JPA
        // (suppose cascade OK sur items)
        orderDAO.findById(orderId);

        logDAO.logOrderDeletion(orderId);
    }

    // =========================
    // READ METHODS
    // =========================
    public Order getOrderWithItems(Long id) {
        return orderDAO.findByIdWithItems(id);
    }

    public List<Order> getAllOrders() {
        return orderDAO.findAll();
    }

    public List<Order> getOrdersByUser(Long userId) {
        return orderDAO.findByUserId(userId);
    }

    public List<Order> getOrdersByStatus(OrderStatus status) {
        return orderDAO.findByStatus(status);
    }

    public List<Order> getRecentOrders(int limit) {
        return orderDAO.findRecent(limit);
    }
}
