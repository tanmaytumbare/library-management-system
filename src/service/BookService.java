package service;

import model.Book;

import java.util.*;

public class BookService {
    //Singleton instance
    private static BookService bookService = new BookService();
    //Map<ISBN, Book>
    private static Map<Long, Book> bookStore = new HashMap<>();

    //private Constructor (Singleton)
    private BookService() {
    }

    public static BookService getBookService() {
        return bookService;
    }

    public static Map<Long, Book> getBookStore() {
        return bookStore;
    }

    public Book addBook(Book b) throws IllegalArgumentException {
        if(Objects.isNull(b) || Objects.isNull(b.getIsbn())){
            throw new IllegalArgumentException("Book and ISBN cannot be null");
        }
        if(bookStore.containsKey(b.getIsbn())){
            throw new IllegalArgumentException("Book already exists");
        }
        bookStore.put(b.getIsbn(), b);
        return b;
    }

    public Book removeBook(Long isbn){
        if(Objects.isNull(isbn)){
            throw new IllegalArgumentException("ISBN cannot be null");
        }
        if(!bookStore.containsKey(isbn)){
            throw new IllegalArgumentException("Book does not exist");
        }
        Book b = bookStore.get(isbn);
        bookStore.remove(isbn);
        return b;
    }

    public void updateBook(Long isbn, Book b){
        if(Objects.isNull(isbn) || Objects.isNull(b)){
            throw new IllegalArgumentException("ISBN and Book cannot be null");
        }
        if(!bookStore.containsKey(isbn)){
            throw new IllegalArgumentException("Book does not exist");
        }
        bookStore.put(isbn, b);
    }

    public List<Book> getAllBooks(){
        return new ArrayList<>(bookStore.values());
    }

    public Book getBookByIsbn(Long isbn){
        if(Objects.isNull(isbn)){
            throw new IllegalArgumentException("ISBN cannot be null");
        }
        if(!bookStore.containsKey(isbn)){
            throw new IllegalArgumentException("Book does not exist");
        }
        return bookStore.get(isbn);
    }

    public Book getBookByTitle(String title){
        if(Objects.isNull(title)){
            throw new IllegalArgumentException("Title cannot be null");
        }
        for(Book b : bookStore.values()){
            if(b.getTitle().equalsIgnoreCase(title)){
                return b;
            }
        }
        throw new IllegalArgumentException("Book does not exist");
    }

    public Book getBookByAuthor(String author){
        if(Objects.isNull(author)){
            throw new IllegalArgumentException("Author cannot be null");
        }
        for(Book b : bookStore.values()){
            if(b.getAuthor().equalsIgnoreCase(author)){
                return b;
            }
        }
        throw new IllegalArgumentException("Book does not exist");
    }
}
