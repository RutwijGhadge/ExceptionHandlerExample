package Models;

import java.util.UUID;

public class Book {
    private String id;
    private String title;
    private  String author;
    private String ISBN;
    private int publication_year;
    private int totalCopies;
    private int availableCopies;
    private boolean isAvailableToBorrow;

    public Book(int availableCopies, int totalCopies, int publication_year, String ISBN, String author, String title) {
        this.id= UUID.randomUUID().toString();
        this.availableCopies = availableCopies;
        this.totalCopies = totalCopies;
        this.publication_year = publication_year;
        this.ISBN = ISBN;
        this.author = author;
        this.title = title;
        this.isAvailableToBorrow = true;
    }

    public Book(int publication_year, String ISBN, String author, String title){
        this.id= UUID.randomUUID().toString();
        this.publication_year = publication_year;
        this.ISBN = ISBN;
        this.author = author;
        this.title = title;
        this.isAvailableToBorrow=true;
    }


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public int getPublication_year() {
        return publication_year;
    }

    public void setPublication_year(int publication_year) {
        this.publication_year = publication_year;
    }

    public int getTotalCopies() {
        return totalCopies;
    }

    public void setTotalCopies(int totalCopies) {
        this.totalCopies = totalCopies;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    public void setAvailableCopies(int availableCopies) {
        this.availableCopies = availableCopies;
    }
}
