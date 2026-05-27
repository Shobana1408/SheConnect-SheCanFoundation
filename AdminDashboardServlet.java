package com.sheconnect.controller;

import com.sheconnect.dao.RequestDAO;
import com.sheconnect.model.SupportRequest;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/adminDashboard")
public class AdminDashboardServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public AdminDashboardServlet() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        loadDashboard(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        loadDashboard(request, response);
    }

    private void loadDashboard(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("adminUser") == null) {
            response.sendRedirect("admin-login.html");
            return;
        }

        String category = request.getParameter("category");
        String status = request.getParameter("status");

        RequestDAO requestDAO = new RequestDAO();
        List<SupportRequest> requestList = requestDAO.getAllRequests(category, status);

        request.setAttribute("requestList", requestList);
        request.setAttribute("selectedCategory", category);
        request.setAttribute("selectedStatus", status);

        request.getRequestDispatcher("admin-dashboard.jsp").forward(request, response);
    }
}