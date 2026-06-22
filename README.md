# 📖 LibraryMS — SCDD Demo

> A Library Management System built to demonstrate **Software Context Driven Development (SCDD)** —
> a workflow where `.ai/` context files let any AI assistant (Claude, Copilot, Cursor)
> understand the full project and implement features without being told what already exists.

![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2-brightgreen)
![Java](https://img.shields.io/badge/Java-21-orange)
![React](https://img.shields.io/badge/React-18-blue)
![Vite](https://img.shields.io/badge/Vite-5-purple)
![TailwindCSS](https://img.shields.io/badge/Tailwind-3-teal)

---

## 🧠 What is SCDD?

The `.ai/` directory gives every AI assistant the context it needs to work like a teammate:

```
.ai/
├── copilot-instructions.md   ← Read this first every session
├── feature-index.md          ← All 10 features and their status
├── knowledge/
│   ├── domain-model.md       ← Entities, fields, business rules
│   └── api-catalog.md        ← Every endpoint with shapes + status flags
└── features/
    ├── book-management/feature.md    ← Task checklist for F-01..F-03, F-10
    ├── member-management/feature.md  ← Task checklist for F-04, F-05
    └── loan-management/feature.md    ← Task checklist for F-06..F-09
```

**How it works:** Tell Claude *"implement F-01"* → Claude reads `.ai/feature-index.md`,
finds the task in `feature.md`, checks `api-catalog.md`, and fills in the exact stub
already waiting in `BookServiceImpl.java`. Zero repeated context needed.

---

## 🚀 Quick Start

### Prerequisites
- Java 21+
- Maven 3.9+
- Node 18+

### Backend
```bash
cd backend
mvn spring-boot:run
```
- API: http://localhost:8080/api
- Swagger UI: http://localhost:8080/swagger-ui.html
- H2 Console: http://localhost:8080/h2-console (JDBC URL: `jdbc:h2:mem:librarydb`)

### Frontend
```bash
cd frontend
npm install
npm run dev
```
- App: http://localhost:5173

---

## 📊 Feature Progress: 0 / 10

| ID | Feature | Status |
|---|---|---|
| F-01 | List all books | 🔴 TODO |
| F-02 | Get book by ID | 🔴 TODO |
| F-03 | Add a new book | 🔴 TODO |
| F-04 | Register a member | 🔴 TODO |
| F-05 | List all members | 🔴 TODO |
| F-06 | Create a loan (checkout) | 🔴 TODO |
| F-07 | Return a book | 🔴 TODO |
| F-08 | List overdue loans | 🔴 TODO |
| F-09 | Dashboard stats | 🔴 TODO |
| F-10 | Search books | 🔴 TODO |

See `.ai/feature-index.md` for the full roadmap.

---

## 🤖 Implementing a Feature with Claude

```
1. Open Claude and paste: "Read .ai/copilot-instructions.md, then implement F-01"
2. Claude reads context, finds the stub in BookServiceImpl.java
3. Claude fills in the implementation following domain-model.md rules
4. Claude updates the TODO comment in feature.md to [x]
5. You push the commit. Done.
```

Each feature typically takes 1–3 Claude turns.

---

## 🌿 Branches

| Branch | Purpose |
|---|---|
| `main` | Stable scaffold — the starting point |
| `develop` | Active development — work here |

```bash
git checkout develop   # always work on develop
git checkout main      # merge here when a feature is done
```

---

## 🐳 Docker (optional)

```bash
docker-compose up
```

Starts: PostgreSQL + Spring Boot backend + React frontend.

---

## License

MIT
