<%@ page import="java.util.List" %>
<%@ page import="com.sheconnect.model.SupportRequest" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<%
    String adminUser = (String) session.getAttribute("adminUser");

    if (adminUser == null) {
        response.sendRedirect("admin-login.html");
        return;
    }

    List<SupportRequest> requestList = (List<SupportRequest>) request.getAttribute("requestList");

    String selectedCategory = (String) request.getAttribute("selectedCategory");
    String selectedStatus = (String) request.getAttribute("selectedStatus");

    if (selectedCategory == null) {
        selectedCategory = "All";
    }

    if (selectedStatus == null) {
        selectedStatus = "All";
    }

    int totalRequests = 0;
    int pendingCount = 0;
    int reviewedCount = 0;
    int resolvedCount = 0;

    if (requestList != null) {
        totalRequests = requestList.size();

        for (SupportRequest item : requestList) {
            if ("Pending".equals(item.getStatus())) {
                pendingCount++;
            } else if ("Reviewed".equals(item.getStatus())) {
                reviewedCount++;
            } else if ("Resolved".equals(item.getStatus())) {
                resolvedCount++;
            }
        }
    }
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Admin Dashboard | SheConnect</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<header class="dashboard-header">
    <div>
        <h2>SheConnect Admin Dashboard</h2>
        <p>Welcome, <strong><%= adminUser %></strong></p>
    </div>

    <a href="logout" class="btn logout-btn">Logout</a>
</header>

<section class="dashboard-section">

    <div class="stats-grid">
        <div class="stat-card">
            <h3><%= totalRequests %></h3>
            <p>Total Requests</p>
        </div>

        <div class="stat-card">
            <h3><%= pendingCount %></h3>
            <p>Pending</p>
        </div>

        <div class="stat-card">
            <h3><%= reviewedCount %></h3>
            <p>Reviewed</p>
        </div>

        <div class="stat-card">
            <h3><%= resolvedCount %></h3>
            <p>Resolved</p>
        </div>
    </div>

    <div class="filter-card">
        <form action="adminDashboard" method="get" class="filter-form">

            <div>
                <label for="category">Filter by Category</label>
                <select name="category" id="category">
                    <option value="All" <%= "All".equals(selectedCategory) ? "selected" : "" %>>All</option>
                    <option value="Volunteer Request" <%= "Volunteer Request".equals(selectedCategory) ? "selected" : "" %>>Volunteer Request</option>
                    <option value="Donation Inquiry" <%= "Donation Inquiry".equals(selectedCategory) ? "selected" : "" %>>Donation Inquiry</option>
                    <option value="Mentorship Support" <%= "Mentorship Support".equals(selectedCategory) ? "selected" : "" %>>Mentorship Support</option>
                    <option value="General Message" <%= "General Message".equals(selectedCategory) ? "selected" : "" %>>General Message</option>
                </select>
            </div>

            <div>
                <label for="status">Filter by Status</label>
                <select name="status" id="status">
                    <option value="All" <%= "All".equals(selectedStatus) ? "selected" : "" %>>All</option>
                    <option value="Pending" <%= "Pending".equals(selectedStatus) ? "selected" : "" %>>Pending</option>
                    <option value="Reviewed" <%= "Reviewed".equals(selectedStatus) ? "selected" : "" %>>Reviewed</option>
                    <option value="Resolved" <%= "Resolved".equals(selectedStatus) ? "selected" : "" %>>Resolved</option>
                </select>
            </div>

            <button type="submit" class="btn primary-btn">Apply Filter</button>
        </form>
    </div>

    <div class="table-card">
        <h3>Submitted Requests</h3>

        <div class="table-wrapper">
            <table>
                <thead>
                    <tr>
                        <th>Reference ID</th>
                        <th>Name</th>
                        <th>Email</th>
                        <th>Phone</th>
                        <th>Category</th>
                        <th>Message</th>
                        <th>Status</th>
                        <th>Submitted At</th>
                        <th>Update</th>
                    </tr>
                </thead>

                <tbody>
                    <%
                        if (requestList != null && !requestList.isEmpty()) {
                            for (SupportRequest item : requestList) {
                    %>

                    <tr>
                        <td><%= item.getReferenceId() %></td>
                        <td><%= item.getName() %></td>
                        <td><%= item.getEmail() %></td>
                        <td><%= item.getPhone() %></td>
                        <td><%= item.getCategory() %></td>
                        <td><%= item.getMessage() %></td>
                        <td>
                            <span class="status-badge <%= item.getStatus().toLowerCase() %>">
                                <%= item.getStatus() %>
                            </span>
                        </td>
                        <td><%= item.getSubmittedAt() %></td>
                        <td>
                            <form action="updateStatus" method="post" class="status-form">
                                <input type="hidden" name="id" value="<%= item.getId() %>">

                                <select name="status">
                                    <option value="Pending" <%= "Pending".equals(item.getStatus()) ? "selected" : "" %>>Pending</option>
                                    <option value="Reviewed" <%= "Reviewed".equals(item.getStatus()) ? "selected" : "" %>>Reviewed</option>
                                    <option value="Resolved" <%= "Resolved".equals(item.getStatus()) ? "selected" : "" %>>Resolved</option>
                                </select>

                                <button type="submit" class="small-btn">Update</button>
                            </form>
                        </td>
                    </tr>

                    <%
                            }
                        } else {
                    %>

                    <tr>
                        <td colspan="9" class="empty-row">No requests found.</td>
                    </tr>

                    <%
                        }
                    %>
                </tbody>
            </table>
        </div>
    </div>

</section>

</body>
</html>