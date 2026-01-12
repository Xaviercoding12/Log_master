package com.logmaster.logmaster.dao.mongo;

import com.logmaster.logmaster.entity.OrderStatus;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.ejb.Stateless;

import org.bson.Document;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import static com.mongodb.client.model.Filters.eq;
import static com.mongodb.client.model.Sorts.descending;

@Stateless
public class LogDAO {

    private MongoClient mongoClient;
    private MongoDatabase database;
    private MongoCollection<Document> logsCollection;

    // =========================
    // INITIALISATION
    // =========================
    @PostConstruct
    public void init() {
        mongoClient = MongoClients.create("mongodb://localhost:27017");
        database = mongoClient.getDatabase("logmaster_db");
        logsCollection = database.getCollection("application_logs");

        // Index pour performances (exigé dans le document)
        logsCollection.createIndex(new Document("timestamp", -1));
        logsCollection.createIndex(new Document("level", 1));
        logsCollection.createIndex(new Document("service", 1));
        logsCollection.createIndex(new Document("event_type", 1));
    }

    // =========================
    // LOGGING MÉTIER
    // =========================

    /**
     * Logger la création d'une commande
     */
    public void logOrderCreation(Long orderId,
                                 String userEmail,
                                 BigDecimal amount,
                                 String address) {

        Document log = new Document()
                .append("timestamp", new Date())
                .append("level", "INFO")
                .append("event_type", "ORDER_CREATED")
                .append("service", "order-service")
                .append("message", "New order created")
                .append("metadata", new Document()
                        .append("order_id", orderId)
                        .append("user_email", userEmail)
                        .append("amount", amount.doubleValue())
                        .append("shipping_address", address));

        logsCollection.insertOne(log);
    }

    /**
     * Logger un changement de statut
     */
    public void logStatusChange(Long orderId,
                                OrderStatus oldStatus,
                                OrderStatus newStatus) {

        Document log = new Document()
                .append("timestamp", new Date())
                .append("level", "INFO")
                .append("event_type", "ORDER_STATUS_CHANGED")
                .append("service", "order-service")
                .append("message",
                        String.format("Order status changed: %s → %s",
                                oldStatus, newStatus))
                .append("metadata", new Document()
                        .append("order_id", orderId)
                        .append("old_status", oldStatus.name())
                        .append("new_status", newStatus.name()));

        logsCollection.insertOne(log);
    }

    /**
     * Logger une annulation de commande
     */
    public void logOrderCancellation(Long orderId, String reason) {

        Document log = new Document()
                .append("timestamp", new Date())
                .append("level", "WARNING")
                .append("event_type", "ORDER_CANCELLED")
                .append("service", "order-service")
                .append("message", "Order cancelled: " + reason)
                .append("metadata", new Document()
                        .append("order_id", orderId)
                        .append("reason", reason));

        logsCollection.insertOne(log);
    }

    /**
     * Logger une suppression définitive
     */
    public void logOrderDeletion(Long orderId) {

        Document log = new Document()
                .append("timestamp", new Date())
                .append("level", "WARNING")
                .append("event_type", "ORDER_DELETED")
                .append("service", "order-service")
                .append("message", "Order permanently deleted")
                .append("metadata",
                        new Document("order_id", orderId));

        logsCollection.insertOne(log);
    }

    /**
     * Logger une erreur système
     */
    public void logError(String service,
                         String message,
                         String stackTrace) {

        Document log = new Document()
                .append("timestamp", new Date())
                .append("level", "ERROR")
                .append("event_type", "SYSTEM_ERROR")
                .append("service", service)
                .append("message", message)
                .append("stack_trace", stackTrace);

        logsCollection.insertOne(log);
    }

    // =========================
    // CONSULTATION DES LOGS
    // =========================

    public List<Document> getRecentLogs(int limit) {
        return logsCollection.find()
                .sort(descending("timestamp"))
                .limit(limit)
                .into(new ArrayList<>());
    }

    public List<Document> getLogsByLevel(String level, int limit) {
        return logsCollection.find(eq("level", level))
                .sort(descending("timestamp"))
                .limit(limit)
                .into(new ArrayList<>());
    }

    public List<Document> getLogsByService(String service, int limit) {
        return logsCollection.find(eq("service", service))
                .sort(descending("timestamp"))
                .limit(limit)
                .into(new ArrayList<>());
    }

    // =========================
    // STATISTIQUES
    // =========================

    public long countByLevel(String level) {
        return logsCollection.countDocuments(eq("level", level));
    }

    public long countErrorLogs() {
        return countByLevel("ERROR");
    }

    public long countWarningLogs() {
        return countByLevel("WARNING");
    }

    /**
     * Top utilisateurs actifs (ORDER_CREATED)
     */
    public List<Document> getTopActiveUsers(int limit) {

        List<Document> pipeline = Arrays.asList(
                new Document("$match",
                        new Document("event_type", "ORDER_CREATED")),

                new Document("$group",
                        new Document("_id", "$metadata.user_email")
                                .append("order_count",
                                        new Document("$sum", 1))),

                new Document("$sort",
                        new Document("order_count", -1)),

                new Document("$limit", limit)
        );

        return logsCollection.aggregate(pipeline)
                .into(new ArrayList<>());
    }

    /**
     * Statistiques par type d'événement
     */
    public List<Document> getEventStatistics() {

        List<Document> pipeline = Arrays.asList(
                new Document("$group",
                        new Document("_id", "$event_type")
                                .append("count",
                                        new Document("$sum", 1))),

                new Document("$sort",
                        new Document("count", -1))
        );

        return logsCollection.aggregate(pipeline)
                .into(new ArrayList<>());
    }

    /**
     * Erreurs par service sur les dernières 24h
     */
    public List<Document> getErrorsByServiceLast24h() {

        Date twentyFourHoursAgo =
                new Date(System.currentTimeMillis() - 86_400_000);

        List<Document> pipeline = Arrays.asList(
                new Document("$match",
                        new Document("level", "ERROR")
                                .append("timestamp",
                                        new Document("$gte",
                                                twentyFourHoursAgo))),

                new Document("$group",
                        new Document("_id", "$service")
                                .append("error_count",
                                        new Document("$sum", 1))
                                .append("last_error",
                                        new Document("$max", "$timestamp"))),

                new Document("$sort",
                        new Document("error_count", -1))
        );

        return logsCollection.aggregate(pipeline)
                .into(new ArrayList<>());
    }

    /**
     * Distribution des logs par heure (24h)
     */
    public List<Document> getLogsDistributionByHour() {

        Date twentyFourHoursAgo =
                new Date(System.currentTimeMillis() - 86_400_000);

        List<Document> pipeline = Arrays.asList(
                new Document("$match",
                        new Document("timestamp",
                                new Document("$gte",
                                        twentyFourHoursAgo))),

                new Document("$addFields",
                        new Document("hour",
                                new Document("$hour", "$timestamp"))),

                new Document("$group",
                        new Document("_id",
                                new Document("hour", "$hour")
                                        .append("level", "$level"))
                                .append("count",
                                        new Document("$sum", 1))),

                new Document("$sort",
                        new Document("_id.hour", 1))
        );

        return logsCollection.aggregate(pipeline)
                .into(new ArrayList<>());
    }

    // =========================
    // CLEANUP
    // =========================
    @PreDestroy
    public void cleanup() {
        if (mongoClient != null) {
            mongoClient.close();
        }
    }
}
