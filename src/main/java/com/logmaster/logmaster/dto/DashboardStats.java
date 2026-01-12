package com.logmaster.logmaster.dto;

import org.bson.Document;

import java.util.List;

public class DashboardStats {

    // Orders
    private long pendingOrders;
    private long deliveredOrders;
    private long cancelledOrders;

    // Logs
    private long errorCount;
    private long warningCount;

    private List<Document> recentLogs;
    private List<Document> topActiveUsers;
    private List<Document> eventStatistics;
    private List<Document> errorsByService;

    // getters & setters
    public long getPendingOrders() { return pendingOrders; }
    public void setPendingOrders(long pendingOrders) { this.pendingOrders = pendingOrders; }

    public long getDeliveredOrders() { return deliveredOrders; }
    public void setDeliveredOrders(long deliveredOrders) { this.deliveredOrders = deliveredOrders; }

    public long getCancelledOrders() { return cancelledOrders; }
    public void setCancelledOrders(long cancelledOrders) { this.cancelledOrders = cancelledOrders; }

    public long getErrorCount() { return errorCount; }
    public void setErrorCount(long errorCount) { this.errorCount = errorCount; }

    public long getWarningCount() { return warningCount; }
    public void setWarningCount(long warningCount) { this.warningCount = warningCount; }

    public List<Document> getRecentLogs() { return recentLogs; }
    public void setRecentLogs(List<Document> recentLogs) { this.recentLogs = recentLogs; }

    public List<Document> getTopActiveUsers() { return topActiveUsers; }
    public void setTopActiveUsers(List<Document> topActiveUsers) { this.topActiveUsers = topActiveUsers; }

    public List<Document> getEventStatistics() { return eventStatistics; }
    public void setEventStatistics(List<Document> eventStatistics) { this.eventStatistics = eventStatistics; }

    public List<Document> getErrorsByService() { return errorsByService; }
    public void setErrorsByService(List<Document> errorsByService) { this.errorsByService = errorsByService; }
}
