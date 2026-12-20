import model.Book;
import model.Patron;
import service.BookService;
import service.InventoryManagement;
import service.PatronService;

import java.sql.SQLOutput;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class LibraryManagementSystem {
    public static void main(String[] args) {
        System.out.println("---Library Management System Initiated!---");
        BookService _bookService = BookService.getBookService();
        _bookService.addBook(new Book("Srimad BhagwatGita", "Ved Vyasa Ji", 1234567890L, 0000L));
        _bookService.addBook(new Book("Srimad Bhagwatam", "Ved Vyasa Ji", 1234567891L, 0000L));
        _bookService.addBook(new Book("Sarth Sri Dnyaneshwari", "Sant Dnyaneshwar", 1234567892L, 0000L));
        _bookService.addBook(new Book("Śrī Caitanya-caritāmṛta", "Krishnadasa Kaviraja Goswami", 1234567893L, 1600L));
        _bookService.addBook(new Book("Chaitanya Bhagavata", "Vrindavana Dasa Thakura", 1234567894L, 1507l));
        _bookService.addBook(new Book("Srimad Ramayana", "Valmiki Maharshi", 1234567895L, 0000L));

        PatronService _patronService = PatronService.getPatronService();
        _patronService.addPatron(new Patron("Govinda", "govinda@goloka.com", 1234567890l));
        _patronService.addPatron(new Patron("Damodara", "damodara@goloka.com", 1234567891l));
        _patronService.addPatron(new Patron("Gopala", "gopala@goloka.com", 1234567892l));
        _patronService.addPatron(new Patron("Madhava", "madhava@goloka.com", 1234567893l));
        _patronService.addPatron(new Patron("Sri Madhusudana", "madhusudana@goloka.com", 1234567894l));
        _patronService.addPatron(new Patron("Sri Krsna", "krsna@goloka.com", 1234567895l));
        _patronService.addPatron(new Patron("Sri Balarama", "balarama@goloka.com", 1234567896l));
        _patronService.addPatron(new Patron("Sri Gauranga", "gauranga@goloka.com", 1234567897l));
        _patronService.addPatron(new Patron("Sri Nityananda", "nityananda@goloka.com", 1234567897l));
        _patronService.addPatron(new Patron("Sri Gopinath", "gopinatha@goloka.com", 1234567898l));
        _patronService.addPatron(new Patron("Sri Nimai", "nimai@goloka.com", 1234567899l));
        _patronService.addPatron(new Patron("Sri Nitai", "nitai@goloka.com", 1234567900l));

        InventoryManagement _lms = InventoryManagement.getInventoryManagement();
        List<Book> bookList = _lms.getAvailableBooks();
        for(Book b: bookList){
            System.out.println("Title: " + b.getTitle() + ", Author: " + b.getAuthor() + ", ISBN: " + b.getIsbn() + ", Year: " + b.getPublicationYear());
        }

        _lms.checkoutBook(1234567890L, "govinda@goloka.com");

        //Print the list of borrowed books
        System.out.println("\n---List of Borrowed Books---");
        _lms.getBorrowedBooks().forEach(b -> {
            System.out.println("Title: " + b.getTitle() + ", Author: " + b.getAuthor() + ", ISBN: " + b.getIsbn() + ", Year: " + b.getPublicationYear() + "\n");
        });

        System.out.println("Is the book with ISBN 1234567890 available to borrow? " + _lms.isAvailableToBorrow(1234567890L) + "\n");

        _lms.returnBook(1234567890L, "govinda@goloka.com");
        System.out.println("Is the book with ISBN 1234567890 available to borrow? " + _lms.isAvailableToBorrow(1234567890L) + "\n");

    }
}
