package Models;

import java.util.List;
import java.util.UUID;

public class Library {
    private String id;
    private String name;
    private List<Book> books;
    private List<User>userList;

    public Library(String name, List<Book> books, List<User> userList) {
        this.id= UUID.randomUUID().toString();
        this.name = name;
        this.books = books;
        this.userList = userList;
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

    public List<User> getUserList() {
        return userList;
    }

    public void setUserList(List<User> userList) {
        this.userList = userList;
    }

    public List<Book> getBooks() {
        return books;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }
}
