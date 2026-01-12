package com.logmaster.logmaster.controller;

import com.logmaster.logmaster.dto.DashboardStats;
import com.logmaster.logmaster.service.DashboardService;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

    @EJB
    private DashboardService dashboardService;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        try {
            DashboardStats stats = dashboardService.loadDashboard();
            request.setAttribute("stats", stats);

        } catch (Exception e) {
            // Sécurité : ne jamais casser la JSP
            request.setAttribute("stats", new DashboardStats());
            request.setAttribute("error",
                    "Impossible de charger les données du dashboard");
        }

        request.getRequestDispatcher("/WEB-INF/views/dashboard.jsp")
                .forward(request, response);
    }
}
