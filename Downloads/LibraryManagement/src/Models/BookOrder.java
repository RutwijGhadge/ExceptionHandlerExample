package Models;

import java.time.LocalDate;
import java.util.UUID;

public class BookOrder {
    private String id;
    private Book book;
    private User user;
    private BookOrderStatus bookOrderStatus;
    private LocalDate borrowDate;
    private LocalDate returnDate;

    public BookOrder(Book book, User user, BookOrderStatus bookOrderStatus, LocalDate borrowDate, LocalDate returnDate) {
        this.id= UUID.randomUUID().toString();
        this.book = book;
        this.user = user;
        this.bookOrderStatus = bookOrderStatus;
        this.borrowDate = borrowDate;
        this.returnDate = returnDate;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public BookOrderStatus getBookOrderStatus() {
        return bookOrderStatus;
    }

    public void setBookOrderStatus(BookOrderStatus bookOrderStatus) {
        this.bookOrderStatus = bookOrderStatus;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(LocalDate borrowDate) {
        this.borrowDate = borrowDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }
}
