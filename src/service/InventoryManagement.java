package service;

import model.Book;
import model.BorrowingHistory;
import model.Patron;

import java.time.LocalDate;
import java.util.*;

public class InventoryManagement {
    private static InventoryManagement _inventoryManagement = new InventoryManagement();

    private PatronService _patronService = PatronService.getPatronService();
    private BookService _bookService = BookService.getBookService();
    //Map<ISBN, Email>
    private Map<Long, String> borrowedBooks = new HashMap<>();

    //private Constructor (Singleton)
    private InventoryManagement() {
    }

    public static InventoryManagement getInventoryManagement() {
        return _inventoryManagement;
    }

    public void checkoutBook(Long isbn, String emailId) {
        if (Objects.isNull(isbn) || Objects.isNull(emailId)) {
            throw new IllegalArgumentException("ISBN and Email ID cannot be null");
        }
        Patron p = _patronService.getPatronByEmail(emailId);
        Book b = _bookService.getBookByIsbn(isbn);
        if (Objects.isNull(p) || Objects.isNull(b)) {
            throw new IllegalArgumentException("Patron or Book does not exist");
        }
        if (borrowedBooks.containsKey(isbn)) {
            throw new IllegalArgumentException("Book is already borrowed");
        }
        borrowedBooks.put(isbn, emailId);
        _patronService.addBorrowingHistory(emailId, isbn);
    }

    public void returnBook(Long isbn, String emailId) {
        if (Objects.isNull(isbn) || Objects.isNull(emailId)) {
            throw new IllegalArgumentException("ISBN and Email ID cannot be null");
        }
        Patron p = _patronService.getPatronByEmail(emailId);
        Book b = _bookService.getBookByIsbn(isbn);
        if (Objects.isNull(p) || Objects.isNull(b)) {
            throw new IllegalArgumentException("Patron or Book does not exist");
        }
        if (!borrowedBooks.containsKey(isbn)) {
            throw new IllegalArgumentException("Book is not currently borrowed");
        }
        borrowedBooks.remove(isbn);
        _patronService.returnBook(emailId, isbn);
    }

    public boolean isAvailableToBorrow(Long isbn) {
        if (Objects.isNull(isbn)) {
            throw new IllegalArgumentException("ISBN cannot be null");
        }
        return !borrowedBooks.containsKey(isbn);
    }

    public List<Book> getAvailableBooks() {
        List<Book> availableBooks = new ArrayList<>();
        List<Book> books = _bookService.getAllBooks();
        availableBooks = books.stream()
                .filter(b -> !borrowedBooks.containsKey(b.getIsbn()))
                .toList();
        return availableBooks;
    }

    public List<Book> getBorrowedBooks() {
        List<Book> borrowedBooksList = new ArrayList<>();
        List<Book> books = _bookService.getAllBooks();
        borrowedBooksList = books.stream()
                .filter(b -> borrowedBooks.containsKey(b.getIsbn()))
                .toList();
        return borrowedBooksList;
    }

//    public String toString(List<?> lst){
//        StringBuilder sb = new StringBuilder();
//        for(Object item: lst){
//            sb.append(item.toString()).append("\n");
//        }
//        return sb.toString();
//    }
}