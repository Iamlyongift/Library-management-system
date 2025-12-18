package com.lyonscode.services;

import com.lyonscode.models.Book;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class BookService {

    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(int id, String title, String author, boolean isBorrowed) {
        Book book = new Book(id, title, author, isBorrowed);
        books.add(book);
    }

    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in library.");
            return;
        }
        for (Book book : books) {
            System.out.println(book);
        }
    }

    public Book findBookById(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;  // not found
    }

    public void deleteBook(int id) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId() == id) {
                System.out.println("Deleted: " + books.get(i));
                books.remove(i);
                return;
            }
        }
        System.out.println("Book with ID " + id + " not found.");
    }

    public void updateBook(int id, String newTitle, String newAuthor) {
        Book book = findBookById(id);
        if (book == null) {
            System.out.println("Book not found");
            return;
        }

        book.setTitle(newTitle);
        book.setAuthor(newAuthor);
        System.out.println("Book updated successfully");
    }

    public void saveToFile() {
        try {
            FileWriter writer = new FileWriter("books.txt");

            for (Book book : books) {
                writer.write(
                        book.getId() + "," +
                                book.getTitle() + "," +
                                book.getAuthor() + "," +
                                book.isBorrowed() + "\n"
                );
            }
            writer.close();
            System.out.println("Books saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving books");
        }
    }

    public void loadFromFile() {
     File file = new File("books.txt");
     if (!file.exists()) {
         return;
     }
     try{
         Scanner scanner = new Scanner(file);
         while (scanner.hasNextLine()) {
             String line = scanner.nextLine();
             String[] parts = line.split(",");
             int id = Integer.parseInt(parts[0]);
             String title = parts[1];
             String author = parts[2];
             boolean isBorrowed = Boolean.parseBoolean(parts[3]);

             Book book = new Book(id,title,author,isBorrowed);
             books.add(book);
         }
         scanner.close();
         System.out.println("Books loaded successfully");

     } catch (Exception e) {
         System.out.println("Error loading books");
     }
}

}

