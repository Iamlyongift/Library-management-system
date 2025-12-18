package com.lyonscode.models;

public class Book {

    private int id;
    private String title;
    private String author;
    private boolean isBorrowed;

    // Constructor
    public Book(int id, String title, String author, boolean isBorrowed) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isBorrowed = isBorrowed;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setBorrowed(boolean borrowed) {
        isBorrowed = borrowed;
    }

    // Pretty print
    @Override
    public String toString() {
        String status = isBorrowed ? "Borrowed" : "Available";
        return "ID: " + id +
                " | Title: " + title +
                " | Author: " + author +
                " | Status: " + status;
    }
}
