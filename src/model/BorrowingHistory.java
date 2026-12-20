package model;

import java.time.LocalDate;

public class BorrowingHistory {
    private Long isbn;
    private LocalDate borrowedDate;
    private LocalDate returnedDate;

    public BorrowingHistory(Long isbn, LocalDate borrowedDate, LocalDate returnedDate) {
        this.isbn = isbn;
        this.borrowedDate = borrowedDate;
        this.returnedDate = returnedDate;
    }

    public Long getIsbn() {
        return isbn;
    }

    public LocalDate getReturnedDate() {
        return returnedDate;
    }

    public void setReturnedDate(LocalDate returnedDate) {
        this.returnedDate = returnedDate;
    }
}
