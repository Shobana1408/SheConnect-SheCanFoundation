package com.sheconnect.controller;

import com.sheconnect.dao.AdminDAO;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/adminLogin")
public class AdminLoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public AdminLoginServlet() {
        super();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if (username == null || password == null || username.trim().isEmpty() || password.trim().isEmpty()) {
            response.sendRedirect("admin-login.html?error=empty");
            return;
        }

        AdminDAO adminDAO = new AdminDAO();
        boolean isValidAdmin = adminDAO.validateAdmin(username.trim(), password.trim());

        if (isValidAdmin) {
            HttpSession session = request.getSession();
            session.setAttribute("adminUser", username.trim());

            response.sendRedirect("adminDashboard");
        } else {
            response.sendRedirect("admin-login.html?error=invalid");
        }
    }
}