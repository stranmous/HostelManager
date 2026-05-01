# HostelManager

(I developed this project for my OOP Course Final Project)

The ** Hostel Management System** is a comprehensive, role-based Java desktop application engineered to automate and simplify both the administrative and resident-facing operations of a hostel facility. Built to replace traditional paper-based ledgers and disorganized communication channels, the software provides a centralized, digital platform for managing everything from financial tracking to daily maintenance requests.

### 🏗️ Architecture & Technology
Under the hood, the application is powered by a robust **MySQL** relational database connected via Java Database Connectivity (JDBC). The codebase is structured using a multi-tier architecture, maintaining a strict separation of concerns between the user interface and the database logic. Custom read and write modules (`readSql` and `writeSql`) handle all database transactions securely. On the frontend, the system utilizes a custom-built GUI architecture (inherited via a reusable `BaseFrame`), ensuring a consistent and responsive user experience across all screens.

### 🔐 Role-Based Access Control (RBAC)
At its core, the system securely routes users from a unified login gateway into two distinct, feature-rich environments based on their authorization level:

*   **The Manager Module (Admin Control Center):**
    Designed for hostel administrators, this module acts as a complete command center. Managers can seamlessly onboard new residents (`addHosteler`), monitor real-time rent payment statuses and financial dues (`seeRent`), and broadcast global announcements to all residents simultaneously (`UploadNotification`). Additionally, it includes a dedicated helpdesk view to track, manage, and resolve incoming complaints (`seeComplain`) and service requests (`askedServ`).

*   **The Hosteler Module (Resident Dashboard):**
    Designed to give residents full transparency and self-service capabilities. Hostelers are greeted with a personalized dashboard where they can review their personal records (`info`, `Contact`) and track their own rent payment history (`Rent`). It also features a two-way communication portal, allowing residents to view manager announcements (`Notification`) and submit internal support tickets for room maintenance or other administrative needs (`Complain`, `Services`).

### 🎯 Core Objective
By bridging the communication gap between management and residents, this project acts as a practical, end-to-end business solution. It serves as a comprehensive showcase of Object-Oriented Programming (OOP) concepts, relational database design, and functional UI/UX principles in Java.
