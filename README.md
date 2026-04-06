Finance Data Processing and Access Control Backend

Description:
This project is a backend application built using Spring Boot for managing financial data. It allows users to create and manage transactions like income and expenses while controlling access based on user roles. The system is designed to provide clean APIs for both data handling and dashboard insights.

Tech Stack:
Java
Spring Boot
Spring JDBC
MySQL
REST APIs
Postman

User Roles:
The system supports different roles with specific permissions:
Viewer – Can only view data and dashboard
Analyst – Can view records and access summaries
Admin – Full access including managing users and transactions

Features:
User Management
Create and manage users
Assign roles
Activate or deactivate users
Financial Records
Add income and expense entries
Update and delete records
Filter records by type, category, and date
Dashboard APIs
Total income and expenses
Net balance
Category-wise summary
Recent transactions
Access Control
Role-based restrictions are applied to APIs
Users can only perform actions allowed for their role
Validation & Error Handling
Basic input validation is implemented
Proper error messages and status codes are returned

 Database Design:

Users Table:
id
name
role
status

Transactions Table:
id
amount
type
category
date
notes
user_id

 API Endpoints:
User APIs
POST /users
GET /users
PUT /users/{id}
DELETE /users/{id}
Transaction APIs
POST /transactions
GET /transactions
PUT /transactions/{id}
DELETE /transactions/{id}
Dashboard APIs
GET /dashboard/summary
GET /dashboard/category-summary
GET /dashboard/recent
⚙️ Setup Instructions
Clone the repository
Update MySQL configuration in application.properties
Run the application
mvn spring-boot:run

Testing
All APIs were tested using Postman.

🔐 Assumptions
Authentication is not implemented; user role is assumed or passed in requests
Roles are predefined (Admin, Analyst, Viewer)
