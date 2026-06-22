# 📡 API Catalog — LibraryMS

Base URL: `http://localhost:8080/api`

🔴 TODO | 🟡 IN PROGRESS | 🟢 DONE

---

## Books

| Method | Path | Description | Status | Feature |
|---|---|---|---|---|
| GET | /books | List all books | 🔴 TODO | F-01 |
| GET | /books/{id} | Get book by ID | 🔴 TODO | F-02 |
| POST | /books | Add a new book | 🔴 TODO | F-03 |
| GET | /books/search?q= | Search by title/author | 🔴 TODO | F-10 |

### POST /books — Request Body
```json
{
  "isbn": "978-0743273565",
  "title": "The Great Gatsby",
  "author": "F. Scott Fitzgerald",
  "publishedYear": 1925,
  "totalCopies": 3
}
```

### GET /books — Response
```json
[
  {
    "id": 1,
    "isbn": "978-0743273565",
    "title": "The Great Gatsby",
    "author": "F. Scott Fitzgerald",
    "publishedYear": 1925,
    "totalCopies": 3,
    "availableCopies": 2
  }
]
```

---

## Members

| Method | Path | Description | Status | Feature |
|---|---|---|---|---|
| POST | /members | Register a member | 🔴 TODO | F-04 |
| GET | /members | List all members | 🔴 TODO | F-05 |

### POST /members — Request Body
```json
{
  "firstName": "Jane",
  "lastName": "Smith",
  "email": "jane@example.com",
  "phone": "555-0100"
}
```

### GET /members — Response
```json
[
  {
    "id": 1,
    "memberNumber": "MEM-00001",
    "firstName": "Jane",
    "lastName": "Smith",
    "email": "jane@example.com",
    "status": "ACTIVE",
    "joinedAt": "2024-01-15",
    "activeLoansCount": 1
  }
]
```

---

## Loans

| Method | Path | Description | Status | Feature |
|---|---|---|---|---|
| POST | /loans | Check out a book | 🔴 TODO | F-06 |
| PUT | /loans/{id}/return | Return a book | 🔴 TODO | F-07 |
| GET | /loans/overdue | List overdue loans | 🔴 TODO | F-08 |

### POST /loans — Request Body
```json
{ "memberId": 1, "bookId": 3 }
```

### POST /loans — Response 201
```json
{
  "id": 1,
  "memberName": "Jane Smith",
  "bookTitle": "The Great Gatsby",
  "loanDate": "2024-01-15",
  "dueDate": "2024-01-29",
  "status": "ACTIVE"
}
```

### POST /loans — Error Responses
- 404: Member or Book not found
- 422: No copies available / Member suspended / Loan limit reached

---

## Dashboard

| Method | Path | Description | Status | Feature |
|---|---|---|---|---|
| GET | /dashboard/stats | Summary counts | 🔴 TODO | F-09 |

### GET /dashboard/stats — Response
```json
{
  "totalBooks": 42,
  "totalMembers": 18,
  "activeLoans": 7,
  "overdueLoans": 2
}
```
