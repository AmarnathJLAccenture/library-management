# 📦 Domain Model — LibraryMS

## Entities

### Book
| Field | Type | Rules |
|---|---|---|
| id | Long | PK, auto |
| isbn | String | NOT NULL, UNIQUE, max 13 |
| title | String | NOT NULL, max 500 |
| author | String | NOT NULL, max 200 (simplified — no Author entity in v1) |
| publishedYear | Integer | optional |
| totalCopies | Integer | NOT NULL, min 1 |
| availableCopies | Integer | NOT NULL, min 0, system-managed |

**Rules:**
- `availableCopies` decrements on loan, increments on return
- Cannot loan a book when `availableCopies = 0` → HTTP 422
- ISBN must be unique

---

### Member
| Field | Type | Rules |
|---|---|---|
| id | Long | PK, auto |
| memberNumber | String | NOT NULL, UNIQUE, system-generated e.g. "MEM-00001" |
| firstName | String | NOT NULL |
| lastName | String | NOT NULL |
| email | String | NOT NULL, UNIQUE, valid format |
| phone | String | optional |
| status | MemberStatus | NOT NULL, default ACTIVE |
| joinedAt | LocalDate | NOT NULL, set on creation |

**MemberStatus:** `ACTIVE`, `SUSPENDED`

**Rules:**
- Only `ACTIVE` members can borrow books
- Max 3 active loans per member → HTTP 422 if exceeded
- Email must be unique

---

### Loan
| Field | Type | Rules |
|---|---|---|
| id | Long | PK, auto |
| book | Book | NOT NULL, ManyToOne |
| member | Member | NOT NULL, ManyToOne |
| loanDate | LocalDate | set by server on creation |
| dueDate | LocalDate | loanDate + 14 days |
| returnDate | LocalDate | null until returned |
| status | LoanStatus | ACTIVE → RETURNED |

**LoanStatus:** `ACTIVE`, `RETURNED`, `OVERDUE`

**Rules:**
- Overdue = ACTIVE loan where dueDate < today
- Fine = daysOverdue × $0.50 (calculated on return)
- Cannot return an already-returned loan → HTTP 422

---

## Relationships
```
Member ──< Loan >── Book
(one member can have many loans; one book can appear in many loans)
```
