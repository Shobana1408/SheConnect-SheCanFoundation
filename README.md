\# SheConnect – She Can Foundation Support \& Volunteer Portal



SheConnect is a full-stack web application developed for the She Can Foundation internship task.  

Instead of creating only a basic contact form, this project works as a small support and volunteer request management portal.



Users can submit requests related to volunteering, donations, mentorship, or general support. Each request is stored in an SQL database with a unique reference ID. Admins can log in, view submitted requests, filter them, and update their status.



\---



\## Project Objective



The main objective of this project is to create a simple but meaningful web application for She Can Foundation using basic full-stack technologies.



This project includes:



\- User request form

\- Form validation

\- SQL database integration

\- Unique reference ID generation

\- Admin login

\- Admin dashboard

\- Request status management

\- Responsive design



\---



\## Tech Stack



\### Frontend

\- HTML

\- CSS

\- JavaScript



\### Backend

\- Core Java

\- Java Servlets

\- JDBC



\### Database

\- MySQL / SQL



\### Server

\- Apache Tomcat



\---



\## Features



\### User Side



\- Clean landing page for She Can Foundation

\- Support and volunteer request form

\- Fields for name, email, phone number, category, and message

\- Category options:

&#x20; - Volunteer Request

&#x20; - Donation Inquiry

&#x20; - Mentorship Support

&#x20; - General Message

\- JavaScript form validation

\- Success message after form submission

\- Unique reference ID for each request

\- Request tracking using email and reference ID



\### Admin Side



\- Secure admin login

\- Admin dashboard

\- View all submitted requests

\- Filter requests by category or status

\- Update request status:

&#x20; - Pending

&#x20; - Reviewed

&#x20; - Resolved

\- Logout option



\---



\## Folder Structure



```text

SheConnect-SheCanFoundation/

│

├── README.md

├── LICENSE

├── .gitignore

│

├── database/

│   └── sheconnect\_db.sql

│

├── src/

│   └── main/

│       │

│       ├── java/

│       │   └── com/

│       │       └── sheconnect/

│       │           │

│       │           ├── controller/

│       │           │   ├── RequestServlet.java

│       │           │   ├── TrackRequestServlet.java

│       │           │   ├── AdminLoginServlet.java

│       │           │   ├── AdminDashboardServlet.java

│       │           │   ├── UpdateStatusServlet.java

│       │           │   └── LogoutServlet.java

│       │           │

│       │           ├── dao/

│       │           │   ├── DBConnection.java

│       │           │   ├── RequestDAO.java

│       │           │   └── AdminDAO.java

│       │           │

│       │           ├── model/

│       │           │   ├── SupportRequest.java

│       │           │   └── Admin.java

│       │           │

│       │           └── util/

│       │               ├── ValidationUtil.java

│       │               └── ReferenceIdGenerator.java

│       │

│       └── webapp/

│           │

│           ├── index.html

│           ├── request-form.html

│           ├── success.jsp

│           ├── track-request.html

│           ├── track-result.jsp

│           ├── admin-login.html

│           ├── admin-dashboard.jsp

│           │

│           ├── css/

│           │   └── style.css

│           │

│           ├── js/

│           │   └── script.js

│           │

│           ├── images/

│           │   ├── logo.png

│           │   └── hero.png

│           │

│           └── WEB-INF/

│               └── web.xml

