
# 🛡️ AegisOps – Security Information and Event Management Platform

AegisOps is a web-based SIEM platform built to monitor security events, manage alerts, investigate incidents, track Indicators of Compromise (IOCs), and maintain audit logs through a centralized dashboard.

## 🚀 Features

- **Security Dashboard** – Centralized overview of security activities.
- **Alert Management** – View and manage security alerts.
- **Event Monitoring** – Monitor and investigate security events.
- **Incident Management** – Track and manage security incidents.
- **IOC Management** – Maintain Indicators of Compromise.
- **Audit Logging** – Track important system activities.
- **JWT Authentication** – Secure token-based authentication.
- **Role-Based Access Control** – Admin, Analyst, and Viewer roles.
- **Password Security** – Argon2 password hashing.
- **Protected Routes** – Restrict access to authorized users.

## 🧰 Tech Stack

### Backend
- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- JWT Authentication
- Maven
- H2 Database

### Frontend
- React
- TypeScript
- Vite
- Material UI

### Tools
- Git & GitHub
- Docker
- VS Code

## 🏗️ Architecture

AegisOps follows a frontend-backend architecture:

```text
             AegisOps
                 |
       React + TypeScript
                 |
             REST APIs
                 |
       Spring Boot Backend
                 |
       Spring Security + JWT
                 |
             H2 Database
```

## ⚙️ Getting Started

### Prerequisites
- Java 21
- Node.js and npm
- Git

### 1. Clone the repository

```bash
git clone https://github.com/Tushar2004-agg/AegisOps.git
cd AegisOps
```

### 2. Configure environment variables

Set the following variables before starting the backend:

```powershell
$env:JWT_SECRET="YOUR_LONG_RANDOM_SECRET"
$env:DEMO_ADMIN_PASSWORD="YOUR_ADMIN_PASSWORD"
$env:DEMO_ANALYST_PASSWORD="YOUR_ANALYST_PASSWORD"
$env:DEMO_VIEWER_PASSWORD="YOUR_VIEWER_PASSWORD"
```

Use your own strong passwords and a secure random JWT secret. Never commit real credentials.

### 3. Start the backend

```powershell
.\mvnw.cmd spring-boot:run
```

Backend runs at:

`http://localhost:8081`

### 4. Start the frontend

Open another terminal:

```powershell
cd frontend
npm install
npm run dev
```

Frontend runs at:

`http://localhost:5173`

## 🔐 Security

- JWT-based authentication
- Role-based authorization
- Argon2 password hashing
- Protected API endpoints
- Environment-based secret configuration
- Audit logging

## 👨‍💻 Author

**Tushar Aggarwal**

B.Tech Computer Science and Engineering

GitHub: [Tushar2004-agg](https://github.com/Tushar2004-agg)

---

⭐ If you find this project interesting, consider giving it a star!
