# CodeForge AI 🚀
### An AI-Powered Full-Stack Code Generation Platform

> Inspired by [Lovable.dev](https://lovable.dev) — a platform that lets users build full-stack web apps through natural language prompts powered by AI.

---

## 📌 Project Overview

**CodeForge AI** is a backend system built with **Java Spring Boot** that replicates the core architecture of an AI-assisted development platform. Users can create projects, collaborate with team members, interact with AI via chat sessions, and track usage — all managed through a well-structured relational data model.

This project is being built incrementally as a learning exercise to understand how real-world SaaS platforms are architected.

---

## 🛠️ Tech Stack

| Layer        | Technology                  |
|--------------|-----------------------------|
| Language     | Java 17+                    |
| Framework    | Spring Boot                 |
| ORM          | Spring Data JPA / Hibernate |
| Boilerplate  | Lombok                      |
| Build Tool   | Maven                       |
| Database     | (PostgreSQL / MySQL — TBD)  |
| Version Control | Git + GitHub             |

---

## 📐 Architecture & ER Diagram

> ER Diagram designed using [Eraser.io](https://eraser.io)

![ER Diagram](docs/ER_diagram.png)

---

## ✅ Progress Tracker

### Phase 1 — Domain & Entity Layer *(Completed)*

Designed and implemented the full entity model covering all core business domains:

#### 🗂️ Entities

| Entity          | Description                                                       |
|-----------------|-------------------------------------------------------------------|
| `User`          | Platform user with authentication details                        |
| `Project`       | A code project created by a user                                 |
| `ProjectFile`   | Individual files belonging to a project                          |
| `ProjectMember` | Many-to-many relationship between Users and Projects with roles  |
| `ChatSession`   | A conversation session tied to a project                         |
| `ChatMessage`   | Individual messages within a chat session                        |
| `Plan`          | Subscription plan definitions (Free, Pro, etc.)                  |
| `Subscription`  | Links a User to a Plan with billing details                      |
| `Preview`       | Live preview deployments for a project                           |
| `UsageLog`      | Tracks AI token usage per action (model used, prompt used, etc.) |

#### 🏷️ Enums

| Enum                | Values                          |
|---------------------|---------------------------------|
| `ProjectRole`       | OWNER, MEMBER, VIEWER           |
| `MessageRole`       | USER, ASSISTANT                 |
| `SubscriptionStatus`| ACTIVE, CANCELLED, EXPIRED      |
| `PreviewStatus`     | BUILDING, READY, FAILED         |

#### 🔧 Patterns Used
- **Lombok** — `@Getter`, `@Setter`, `@FieldDefaults` to reduce boilerplate
- **`@FieldDefaults(level = AccessLevel.PRIVATE)`** — enforces encapsulation at class level
- `Instant` for UTC timestamps (`createdAt`)
- Composite key entity `ProjectMemberId` for the join table

---

### Phase 2 — Repository Layer *(Upcoming)*
- Spring Data JPA repositories for all entities
- Custom query methods

### Phase 3 — Service Layer *(Upcoming)*
- Business logic for project management, chat, subscriptions

### Phase 4 — REST API Layer *(Upcoming)*
- Controllers and DTOs
- Request/response models

### Phase 5 — AI Integration *(Upcoming)*
- Integration with an LLM API (OpenAI / Anthropic / Gemini)
- Prompt chaining for code generation

### Phase 6 — Security *(Upcoming)*
- JWT-based authentication
- Role-based access control

---

## 📁 Package Structure

```
com.codingshuttle.projects.lovable.clone
├── entity
│   ├── ChatMessage.java
│   ├── ChatSession.java
│   ├── Plan.java
│   ├── Preview.java
│   ├── Project.java
│   ├── ProjectFile.java
│   ├── ProjectMember.java
│   ├── ProjectMemberId.java
│   ├── Subscription.java
│   ├── UsageLog.java
│   └── User.java
├── enums
│   ├── MessageRole.java
│   ├── PreviewStatus.java
│   ├── ProjectRole.java
│   └── SubscriptionStatus.java
└── LovableCloneApplication.java
```

---

## 🚀 Getting Started

```bash
# Clone the repository
git clone https://github.com/YOUR_USERNAME/codeforge-ai.git

# Navigate to the project
cd codeforge-ai

# Build the project
./mvnw clean install

# Run the application
./mvnw spring-boot:run
```

> ⚙️ Configure your database connection in `src/main/resources/application.properties` before running.

---

## 🧠 Key Learnings So Far

- Designing a normalized relational schema for a SaaS platform
- Using Lombok annotations to keep entity classes clean
- Modeling many-to-many relationships with composite keys in JPA
- Separating domain concerns using enums for status/role fields

---

## 👤 Author

**Your Name**
- GitHub: [https://github.com/Pradeep102005]
- LinkedIn: [https://www.linkedin.com/in/pradeep-palakodeti-950b322bb?utm_source=share_via&utm_content=profile&utm_medium=member_android]

---
