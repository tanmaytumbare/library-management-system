# Library Management System

A Java console application for managing books, patrons, borrowing, and returns.

## Features

- Add, remove, update, and search books
- Add and update patrons
- Track patron borrowing history
- Checkout and return books
- View available and borrowed books

## Project Structure

```text
src/
├── LibraryManagementSystem.java
├── model/
│   ├── Book.java
│   ├── Patron.java
│   └── BorrowingHistory.java
└── service/
    ├── BookService.java
    ├── PatronService.java
    └── InventoryManagement.java
```

## Class Diagram

```mermaid
classDiagram
    class LibraryManagementSystem

    class Book {
        -String title
        -String author
        -Long isbn
        -Long publicationYear
    }

    class Patron {
        -String name
        -String email
        -Long phone
        -List~BorrowingHistory~ borrowingHistory
    }

    class BorrowingHistory {
        -Long isbn
        -LocalDate borrowedDate
        -LocalDate returnedDate
    }

    class BookService {
        -Map~Long, Book~ bookStore
    }

    class PatronService {
        -Map~String, Patron~ patronStore
    }

    class InventoryManagement {
        -Map~Long, String~ borrowedBooks
    }

    LibraryManagementSystem --> BookService
    LibraryManagementSystem --> PatronService
    LibraryManagementSystem --> InventoryManagement

    BookService o-- "*" Book
    PatronService o-- "*" Patron
    Patron "1" *-- "*" BorrowingHistory

    InventoryManagement --> BookService
    InventoryManagement --> PatronService
    InventoryManagement --> "*" Book : tracks availability
```

## Design Pattern

The application uses the **Singleton pattern** in `BookService`, `PatronService`, and `InventoryManagement`. This gives the application one shared service instance and consistent in-memory state.

## Requirements

- Java JDK 17 or later

## Run the Application

From the project root:

```powershell
javac -d out src\model\*.java src\service\*.java src\LibraryManagementSystem.java
java -cp out LibraryManagementSystem
```

## Example Flow

1. Create and add books and patrons.
2. Search or list books.
3. Checkout a book by ISBN and patron email.
4. Return the book.
5. Inspect available books and patron borrowing history.
