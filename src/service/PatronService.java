package service;

import model.BorrowingHistory;
import model.Patron;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class PatronService {
    private static PatronService patronService = new PatronService();
    //Map<Email, Patron>
    private static Map<String, Patron> patronStore = new HashMap<>();

    //private Constructor (Singleton)
    private PatronService() {
    }

    public static PatronService getPatronService(){
        return patronService;
    }

    public Patron addPatron(Patron p) throws IllegalArgumentException {
        if(Objects.isNull(p) || Objects.isNull(p.getEmail())){
            throw new IllegalArgumentException("Patron and Email cannot be null");
        }
        if(patronStore.containsKey(p.getEmail())){
            throw new IllegalArgumentException("Patron already exists");
        }
        patronStore.put(p.getEmail(), p);
        return p;
    }

    public void updatePatron(String email, Patron p) throws IllegalArgumentException {
        if(Objects.isNull(email) || Objects.isNull(p)){
            throw new IllegalArgumentException("Email and Patron cannot be null");
        }
        if(!patronStore.containsKey(email)){
            throw new IllegalArgumentException("Patron does not exist");
        }
        patronStore.put(email, p);
    }

    public Patron getPatronByEmail(String email) throws IllegalArgumentException {
        if(Objects.isNull(email)){
            throw new IllegalArgumentException("Email cannot be null");
        }
        if(!patronStore.containsKey(email)){
            throw new IllegalArgumentException("Patron does not exist");
        }
        return patronStore.get(email);
    }

    public void addBorrowingHistory(String email, Long isbn) throws IllegalArgumentException {
        if(Objects.isNull(email) || Objects.isNull(isbn)){
            throw new IllegalArgumentException("Email and ISBN cannot be null");
        }
        if(!patronStore.containsKey(email)){
            throw new IllegalArgumentException("Patron does not exist");
        }
        if(!BookService.getBookStore().containsKey(isbn)){
            throw new IllegalArgumentException("Book does not exist");
        }
        Patron p = patronStore.get(email);
        p.getBorrowingHistory().add(new BorrowingHistory(isbn, LocalDate.now(), null));
    }

    public void returnBook(String email, Long isbn) throws IllegalArgumentException {
        if(Objects.isNull(email) || Objects.isNull(isbn)){
            throw new IllegalArgumentException("Email and ISBN cannot be null");
        }
        if(!patronStore.containsKey(email)){
            throw new IllegalArgumentException("Patron does not exist");
        }
        Patron p = patronStore.get(email);
        BorrowingHistory history = p.getBorrowingHistory().stream()
                .filter(h -> h.getIsbn().equals(isbn) && h.getReturnedDate() == null)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No borrowing history found for this book"));
        history.setReturnedDate(LocalDate.now());
    }
}
