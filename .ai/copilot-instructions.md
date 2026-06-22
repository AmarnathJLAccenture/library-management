# 🤖 Copilot Instructions — LibraryMS

> This project demonstrates **Software Context Driven Development (SCDD)** —
> a workflow where `.ai/` files give any AI assistant (Claude, Copilot, Cursor)
> full project context so it can work like a team member, not a stranger.
>
> **Start every session by reading this file first.**

---

## What This Project Is

**LibraryMS** is a Library Management System that demonstrates how SCDD accelerates
feature development. The app intentionally ships with only the skeleton — features
are implemented incrementally using the `.ai/` context files as your guide.

**Users:** Librarians who manage books and track member loans.

**Tech Stack:**
- Backend: Spring Boot 3.2, Java 21, H2 (dev), Maven
- Frontend: React 18, Vite, TailwindCSS, React Router v6, Axios

---

## Session Startup — Read in This Order

1. This file — understand the project and rules
2. `.ai/feature-index.md` — which features exist and their status
3. `.ai/knowledge/domain-model.md` — entities and business rules
4. `.ai/knowledge/api-catalog.md` — all API endpoints
5. `features/{target}/feature.md` — the feature you are working on

---

## The 10 SCDD Features (Implementation Roadmap)

These are the 10 features built into this demo, in implementation order:

| # | Feature | Status | Where |
|---|---|---|---|
| F-01 | List all books | 🔴 TODO | FEAT-001 |
| F-02 | Get book by ID | 🔴 TODO | FEAT-001 |
| F-03 | Add a new book | 🔴 TODO | FEAT-001 |
| F-04 | Register a member | 🔴 TODO | FEAT-002 |
| F-05 | List all members | 🔴 TODO | FEAT-002 |
| F-06 | Create a loan (check out) | 🔴 TODO | FEAT-003 |
| F-07 | Return a book | 🔴 TODO | FEAT-003 |
| F-08 | List overdue loans | 🔴 TODO | FEAT-003 |
| F-09 | Dashboard stats | 🔴 TODO | FEAT-003 |
| F-10 | Search books | 🔴 TODO | FEAT-001 |

Each feature has: user story → acceptance criteria → task checklist → files to touch.
That's what makes SCDD work — zero guesswork, full context.

---

## AI Rules

**Always:**
- Check `api-catalog.md` before touching any endpoint
- Follow `domain-model.md` for entity fields — don't invent fields
- Use DTOs in controllers, never raw entities
- Add `// TODO: [F-0X]` on every unimplemented method

**Never:**
- Write business logic in controllers
- Call repositories directly from controllers
- Use inline styles (Tailwind only)
- Modify `.ai/` files unless asked

---

## Definition of Done (per feature)

- [ ] Backend: controller → service → repository chain complete
- [ ] All `// TODO` for this feature resolved
- [ ] Frontend: hook + page renders real data
- [ ] API catalog status updated to 🟢 DONE
- [ ] Feature checklist updated to `[x]`
