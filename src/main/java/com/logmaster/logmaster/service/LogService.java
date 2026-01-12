package com.logmaster.logmaster.service;

import com.logmaster.logmaster.dao.mongo.LogDAO;

import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;

import org.bson.Document;

import java.util.List;

@Stateless
public class LogService {

    @EJB
    private LogDAO logDAO;

    // =========================
    // CONSULTATION
    // =========================
    public List<Document> getRecentLogs(int limit) {
        return logDAO.getRecentLogs(limit);
    }

    public List<Document> getLogsByLevel(String level, int limit) {
        return logDAO.getLogsByLevel(level, limit);
    }

    public List<Document> getLogsByService(String service, int limit) {
        return logDAO.getLogsByService(service, limit);
    }

    // =========================
    // STATISTIQUES
    // =========================
    public long countErrors() {
        return logDAO.countErrorLogs();
    }

    public long countWarnings() {
        return logDAO.countWarningLogs();
    }

    public List<Document> getTopActiveUsers(int limit) {
        return logDAO.getTopActiveUsers(limit);
    }

    public List<Document> getEventStatistics() {
        return logDAO.getEventStatistics();
    }

    public List<Document> getErrorsByServiceLast24h() {
        return logDAO.getErrorsByServiceLast24h();
    }

    public List<Document> getLogsDistributionByHour() {
        return logDAO.getLogsDistributionByHour();
    }
}
