# 🚀 AgileBoard — Agile Project Management Tool

A full-stack **Kanban-style project management platform** built with **Spring Boot**, **Vue.js**, **PostgreSQL**, and **Docker**.

![Stack](https://img.shields.io/badge/Backend-Spring%20Boot%203.2-green) ![Stack](https://img.shields.io/badge/Frontend-Vue.js%203-blue) ![Stack](https://img.shields.io/badge/Database-PostgreSQL%2015-blue) ![Stack](https://img.shields.io/badge/Testing-JUnit%205-orange) ![Stack](https://img.shields.io/badge/Container-Docker-blue)

---

## ✨ Features

### Core Platform
- **Kanban Board** — Drag-and-drop task management across customizable columns (Backlog → To Do → In Progress → In Review → Done)
- **Project Management** — Create and manage multiple projects with unique identifiers
- **Task Tracking** — Full task lifecycle with priorities (Low/Medium/High/Critical), story points, labels, and deadlines
- **Team Collaboration** — Assign tasks to team members, track workload, and manage project membership

### Security & Auth
- **JWT Authentication** — Stateless token-based authentication with secure BCrypt password hashing
- **Role-Based Access Control (RBAC)** — Granular permissions with Admin, Project Manager, Developer, and Viewer roles
- **Method-Level Security** — Spring Security `@PreAuthorize` annotations on sensitive endpoints

### Automation
- **Deadline Reminders** — Scheduled service that checks every hour for tasks with upcoming deadlines
- **Toast Notifications** — Client-side deadline alerts for tasks due within 3 days

### Technical Highlights
- **REST API** — Clean, well-structured RESTful endpoints
- **JUnit 5 Tests** — Unit tests with Mockito and integration tests with MockMvc + H2
- **Docker Compose** — One-command deployment for all services
- **Premium Dark UI** — Glassmorphism, micro-animations, and responsive design

---

## 🏗️ Architecture

```
AgileBoard/
├── backend/                    # Spring Boot 3.2 REST API
│   ├── src/main/java/com/agileboard/
│   │   ├── config/             # Security, JWT, CORS configuration
│   │   ├── controller/         # REST controllers
│   │   ├── dto/                # Data Transfer Objects
│   │   ├── model/              # JPA entities (User, Project, Task, BoardColumn)
│   │   ├── repository/         # Spring Data JPA repositories
│   │   └── service/            # Business logic layer
│   └── src/test/               # JUnit 5 tests
├── frontend/                   # Vue.js 3 + Vite SPA
│   ├── src/
│   │   ├── api/                # Axios HTTP client with JWT interceptors
│   │   ├── assets/             # CSS design system
│   │   ├── components/         # Reusable Vue components
│   │   ├── router/             # Vue Router with auth guards
│   │   ├── store/              # Pinia state management
│   │   └── views/              # Page-level components
│   └── nginx.conf              # Production Nginx config
├── docker-compose.yml          # Multi-service orchestration
└── README.md
```

---

## 🚀 Quick Start

### Prerequisites
- **Java 17+** (or Docker)
- **Node.js 18+** (for frontend dev)
- **Docker & Docker Compose** (for full deployment)
- **PostgreSQL 15** (or use Docker)

### Option 1: Docker Compose (Recommended)

```bash
# Clone and start all services
docker-compose up --build

# Access the app
# Frontend: http://localhost:3000
# Backend API: http://localhost:8080
```

### Option 2: Local Development

#### 1. Start PostgreSQL
```bash
docker run -d --name agileboard-db \
  -e POSTGRES_DB=agileboard \
  -e POSTGRES_USER=agileboard \
  -e POSTGRES_PASSWORD=agileboard_secret \
  -p 5432:5432 \
  postgres:15-alpine
```

#### 2. Start Backend
```bash
cd backend
./mvnw spring-boot:run
# API runs on http://localhost:8080
```

#### 3. Start Frontend
```bash
cd frontend
npm install
npm run dev
# App runs on http://localhost:5173
```

---

## 🔌 API Endpoints

### Authentication
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/register` | Register new user |
| POST | `/api/auth/login` | Login and get JWT token |

### Projects
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/projects` | List user's projects |
| POST | `/api/projects` | Create new project |
| GET | `/api/projects/:id` | Get project with board |
| DELETE | `/api/projects/:id` | Delete project (PM/Admin) |
| POST | `/api/projects/:id/members/:userId` | Add member (PM/Admin) |
| DELETE | `/api/projects/:id/members/:userId` | Remove member (PM/Admin) |

### Tasks
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/projects/:id/tasks` | Create task |
| GET | `/api/projects/:id/tasks` | Get project tasks |
| GET | `/api/tasks/:id` | Get single task |
| PUT | `/api/tasks/:id` | Update task |
| PATCH | `/api/tasks/:id/move` | Move task (drag-and-drop) |
| GET | `/api/tasks/my` | Get my assigned tasks |
| DELETE | `/api/tasks/:id` | Delete task |

---

## 🧪 Running Tests

```bash
cd backend
./mvnw test
```

Tests include:
- **AuthControllerTest** — Registration, login, validation, duplicate detection
- **TaskServiceTest** — CRUD operations, task movement between columns, user task retrieval

---

## 🛠️ Tech Stack

| Layer | Technology |
|-------|-----------|
| Backend | Java 17, Spring Boot 3.2, Spring Security, Spring Data JPA |
| Frontend | Vue.js 3, Vite, Pinia, Vue Router, Axios |
| Database | PostgreSQL 15 |
| Auth | JWT (jjwt 0.12), BCrypt |
| Testing | JUnit 5, Mockito, MockMvc, H2 |
| DevOps | Docker, Docker Compose, Nginx |
| UI/UX | CSS Custom Properties, Glassmorphism, Inter Font |

---

## 📄 License

MIT License — feel free to use this project for learning or production.
