package com.logmaster.logmaster.service;

import com.logmaster.logmaster.dao.jpa.OrderDAO;
import com.logmaster.logmaster.dto.DashboardStats;
import com.logmaster.logmaster.entity.OrderStatus;

import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import java.util.Collections;

@Stateless
public class DashboardService {

    @EJB
    private OrderDAO orderDAO;

    @EJB
    private LogService logService;

    // =========================
    // LOAD DASHBOARD DATA
    // =========================
    public DashboardStats loadDashboard() {

        DashboardStats stats = new DashboardStats();

        // =========================
        // PostgreSQL (JPA)
        // =========================
        stats.setPendingOrders(
                safeCount(() -> orderDAO.countByStatus(OrderStatus.PENDING))
        );

        stats.setDeliveredOrders(
                safeCount(() -> orderDAO.countByStatus(OrderStatus.DELIVERED))
        );

        stats.setCancelledOrders(
                safeCount(() -> orderDAO.countByStatus(OrderStatus.CANCELLED))
        );

        // =========================
        // MongoDB (Logs)
        // =========================
        stats.setErrorCount(
                safeCount(logService::countErrors)
        );

        stats.setWarningCount(
                safeCount(logService::countWarnings)
        );

        stats.setRecentLogs(
                safeList(() -> logService.getRecentLogs(10))
        );

        stats.setTopActiveUsers(
                safeList(() -> logService.getTopActiveUsers(5))
        );

        stats.setEventStatistics(
                safeList(logService::getEventStatistics)
        );

        stats.setErrorsByService(
                safeList(logService::getErrorsByServiceLast24h)
        );

        return stats;
    }

    // =========================
    // SAFETY HELPERS
    // =========================
    private long safeCount(CountSupplier supplier) {
        try {
            return supplier.get();
        } catch (Exception e) {
            return 0;
        }
    }

    private <T> java.util.List<T> safeList(ListSupplier<T> supplier) {
        try {
            return supplier.get();
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }

    // =========================
    // FUNCTIONAL INTERFACES
    // =========================
    @FunctionalInterface
    private interface CountSupplier {
        long get();
    }

    @FunctionalInterface
    private interface ListSupplier<T> {
        java.util.List<T> get();
    }
}
