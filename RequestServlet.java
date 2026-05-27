package com.sheconnect.controller;

import com.sheconnect.dao.RequestDAO;
import com.sheconnect.model.SupportRequest;
import com.sheconnect.util.ReferenceIdGenerator;
import com.sheconnect.util.ValidationUtil;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/submitRequest")
public class RequestServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public RequestServlet() {
        super();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String category = request.getParameter("category");
        String message = request.getParameter("message");

        if (!ValidationUtil.isValidName(name)
                || !ValidationUtil.isValidEmail(email)
                || !ValidationUtil.isValidPhone(phone)
                || !ValidationUtil.isValidCategory(category)
                || !ValidationUtil.isValidMessage(message)) {

            request.setAttribute("errorMessage", "Please enter valid details in all fields.");
            request.getRequestDispatcher("request-form.html").forward(request, response);
            return;
        }

        String referenceId = ReferenceIdGenerator.generateReferenceId();

        SupportRequest supportRequest = new SupportRequest();
        supportRequest.setReferenceId(referenceId);
        supportRequest.setName(name.trim());
        supportRequest.setEmail(email.trim());
        supportRequest.setPhone(phone.trim());
        supportRequest.setCategory(category.trim());
        supportRequest.setMessage(message.trim());
        supportRequest.setStatus("Pending");

        RequestDAO requestDAO = new RequestDAO();
        boolean isSaved = requestDAO.saveRequest(supportRequest);

        if (isSaved) {
            request.setAttribute("referenceId", referenceId);
            request.setAttribute("name", name);
            request.getRequestDispatcher("success.jsp").forward(request, response);
        } else {
            request.setAttribute("errorMessage", "Something went wrong. Please try again.");
            request.getRequestDispatcher("request-form.html").forward(request, response);
        }
    }
}