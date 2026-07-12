package Models;

import java.util.List;
import java.util.UUID;

public class User {
    private String id;
    private String name;
    private String email;
    private String phoneNumber;
    private List<BookOrder> history;  //once bookOrder status is completed then add entry
    private List<BookOrder>currentBorrow;

    public User(List<BookOrder> currentBorrow, List<BookOrder> history, String phoneNumber, String email, String name) {
        this.id= UUID.randomUUID().toString();
        this.currentBorrow = currentBorrow;
        this.history = history;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public List<BookOrder> getHistory() {
        return history;
    }

    public void setHistory(List<BookOrder> history) {
        this.history = history;
    }

    public List<BookOrder> getCurrentBorrow() {
        return currentBorrow;
    }

    public void setCurrentBorrow(List<BookOrder> currentBorrow) {
        this.currentBorrow = currentBorrow;
    }
}
