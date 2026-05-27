package com.sheconnect.controller;

import com.sheconnect.dao.AdminDAO;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/adminRegister")
public class AdminRegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public AdminRegisterServlet() {
        super();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");

        if (username == null || password == null || confirmPassword == null ||
                username.trim().isEmpty() || password.trim().isEmpty() || confirmPassword.trim().isEmpty()) {

            response.sendRedirect("admin-register.html?error=empty");
            return;
        }

        username = username.trim();
        password = password.trim();
        confirmPassword = confirmPassword.trim();

        if (username.length() < 4) {
            response.sendRedirect("admin-register.html?error=username");
            return;
        }

        if (password.length() < 6) {
            response.sendRedirect("admin-register.html?error=password");
            return;
        }

        if (!password.equals(confirmPassword)) {
            response.sendRedirect("admin-register.html?error=match");
            return;
        }

        AdminDAO adminDAO = new AdminDAO();

        if (adminDAO.isUsernameExists(username)) {
            response.sendRedirect("admin-register.html?error=exists");
            return;
        }

        boolean isRegistered = adminDAO.registerAdmin(username, password);

        if (isRegistered) {
            response.sendRedirect("admin-login.html?registered=true");
        } else {
            response.sendRedirect("admin-register.html?error=failed");
        }
    }
}