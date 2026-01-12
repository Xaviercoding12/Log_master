package com.logmaster.logmaster.dao.jpa;

import com.logmaster.logmaster.entity.Order;
import com.logmaster.logmaster.entity.OrderStatus;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;


import java.util.Collections;
import java.util.List;

@Stateless
public class OrderDAO {

    @PersistenceContext
    private EntityManager em;


    public void create(Order order) {
        em.persist(order);
    }

    public Order findById(Long id) {
        return em.find(Order.class, id);
    }


    public Order findByIdWithItems(Long id) {
        return em.createQuery(
                        "SELECT DISTINCT o FROM Order o " +
                                "LEFT JOIN FETCH o.user " +
                                "LEFT JOIN FETCH o.items " +
                                "LEFT JOIN FETCH o.items.product " +
                                "WHERE o.id = :id",
                        Order.class
                )
                .setParameter("id", id)
                .getSingleResult();
    }


    public List<Order> findAll() {
        try {
            return em.createQuery(
                    "SELECT DISTINCT o FROM Order o " +
                            "LEFT JOIN FETCH o.user",
                    Order.class
            ).getResultList();
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }


    public List<Order> findByUserId(Long userId) {
        try {
            return em.createQuery(
                            "SELECT o FROM Order o " +
                                    "WHERE o.user.id = :userId " +
                                    "ORDER BY o.createdAt DESC",
                            Order.class
                    ).setParameter("userId", userId)
                    .getResultList();
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }


    public List<Order> findByStatus(OrderStatus status) {
        try {
            return em.createQuery(
                            "SELECT o FROM Order o " +
                                    "WHERE o.status = :status " +
                                    "ORDER BY o.createdAt DESC",
                            Order.class
                    ).setParameter("status", status)
                    .getResultList();
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }


    public List<Order> findRecent(int limit) {
        try {
            return em.createQuery(
                            "SELECT o FROM Order o " +
                                    "ORDER BY o.createdAt DESC",
                            Order.class
                    ).setMaxResults(limit)
                    .getResultList();
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }


    public long countByStatus(OrderStatus status) {
        try {
            return em.createQuery(
                            "SELECT COUNT(o) FROM Order o WHERE o.status = :status",
                            Long.class
                    ).setParameter("status", status)
                    .getSingleResult();
        } catch (Exception e) {
            return 0;
        }
    }
}
