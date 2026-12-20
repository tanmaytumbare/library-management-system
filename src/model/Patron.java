package model;

import java.util.ArrayList;
import java.util.List;

public class Patron {
    private String name;
    private String email;
    private Long phone;
    private List<BorrowingHistory> borrowingHistory;

    public Patron(String name, String email, Long phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.borrowingHistory = new ArrayList<>();
    }

    public List<BorrowingHistory> getBorrowingHistory() {
        return borrowingHistory;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getPhone() {
        return phone;
    }

    public void setPhone(Long phone) {
        this.phone = phone;
    }
}
