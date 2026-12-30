# AI-Assisted Full-Stack Software Development Training

Welcome to the official source code repository for the **AI-Assisted Software Development Video Course**.

This repository contains step-by-step, branch-by-branch source code designed for developers with Java and Next.js fundamentals who want to build production-ready backend architectures, integrate real supplier sandbox APIs, and master AI coding workflows using **Google Antigravity IDE**.

---

## Tech Stack

- **Backend:** Java 21, Spring Boot, Spring Security (JWT), Spring Data JPA
- **Database:** PostgreSQL
- **Frontend:** Next.js (App Router), TypeScript, Tailwind CSS
- **AI Workflow:** Google Antigravity IDE, AI Agents & Prompt Templates
- **Tools & Deployment:** Docker, Docker Compose, Git, Postman / Bruno

---

## How This Repository Works (Branch Structure)

Each video lesson has its own dedicated Git branch so you can compare your code, debug issues, or jump straight into a specific lesson.

### Branch Naming Convention

`module-<XX>-ep<XX>-<topic>`

Example:

- `module-01-ep01-setup` — Project setup, package structure, and first Health API
- `module-01-ep02-layered-arch` — Layered architecture & constructor injection
- `module-01-ep03-validation` — Standard `ApiResponse<T>` wrapper & request validation
- `module-01-ep04-exception-handling` — Global exception handling (`@RestControllerAdvice`)
- `module-01-ep05-config-cors` — Environment profiles & CORS configuration

_(Additional module branches will be pushed progressively throughout the course.)_

---

## Course Roadmap

| Module | Topic                       | Focus Area                                                             |
| :----- | :-------------------------- | :--------------------------------------------------------------------- |
| **01** | Spring Boot Architecture    | Layered design, DTOs (`record`), Validation, Global Exception Handling |
| **02** | SQL & PostgreSQL Essentials | CRUD, JOINs, GROUP BY, Indexing, Constraints, Row-level Locking        |
| **03** | Spring Data JPA & Security  | Entity mapping, N+1 problem, JWT Auth, Role-based access               |
| **04** | AI Coding Workflow          | Antigravity IDE setup, Workspace rules, Spec-driven planning           |
| **05** | Game Shop: Core Logic       | Products, Orders, Wallet Ledger, `@Transactional` & Locking            |
| **06** | AI-Assisted Feature Dev     | Next.js Admin Dashboard & API integration with AI agents               |
| **07** | Real Supplier Sandbox API   | Auth/HMAC SHA256 signing, Webhooks, Environment profiles               |
| **08** | Code Review & Debugging     | Auditing AI-generated code for security & performance                  |
| **09** | Docker & Deployment         | Containerization, environment variables, production-ready deployment   |

---

## Getting Started (For Students)

### 1. Prerequisites

Make sure you have the following installed on your machine:

- **Java 21 (JDK)**
- **Maven** (or use the included `./mvnw` wrapper)
- **PostgreSQL** (required from Module 02 onward)
- **Node.js 20+** (for the Next.js frontend)
- **Git** & **IDE** (Google Antigravity IDE / IntelliJ / VS Code)

### 2. Clone the Repository

```bash
git clone <your-repository-url>
cd <your-repository-folder>
```
