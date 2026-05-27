<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<%
    String referenceId = (String) request.getAttribute("referenceId");
    String name = (String) request.getAttribute("name");

    if (referenceId == null) {
        referenceId = "Not Available";
    }

    if (name == null) {
        name = "User";
    }
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Request Submitted | SheConnect</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<section class="success-section">
    <div class="success-card">
        <div class="success-icon">✓</div>

        <h2>Request Submitted Successfully</h2>

        <p>
            Thank you, <strong><%= name %></strong>. Your request has been submitted to
            She Can Foundation.
        </p>

        <div class="reference-box">
            <p>Your Reference ID</p>
            <h3><%= referenceId %></h3>
        </div>

        <p class="note">
            Please save this reference ID for future communication.
        </p>

        <div class="success-actions">
            <a href="index.html" class="btn primary-btn">Go to Home</a>
            <a href="request-form.html" class="btn secondary-btn">Submit Another Request</a>
        </div>
    </div>
</section>

</body>
</html>