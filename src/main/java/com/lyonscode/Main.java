package com.lyonscode;

import com.lyonscode.models.Book;
import com.lyonscode.services.BookService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        BookService bookService = new BookService();
        bookService.loadFromFile();

        while (true) {
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Delete Book");
            System.out.println("4. Update Book");
            System.out.println("5. Exit");

            int choice = scanner.nextInt();
            scanner.nextLine(); // VERY IMPORTANT

            switch (choice) {
                case 1:
                    System.out.println("Add Book selected");
                    System.out.println("Enter book Id");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Enter title");
                    String title = scanner.nextLine();
                    System.out.println("Enter author");
                    String author = scanner.nextLine();
                    bookService.addBook(id,title,author,false);
                    System.out.println("Book added successfully");
                    break;
                case 2:
                    bookService.viewBooks();
                    break;
                case 3:
                    System.out.println("Enter book id to delete: ");
                    int deletedID = scanner.nextInt();
                    scanner.nextLine();
                    bookService.deleteBook(deletedID);
                    break;
                case 4:
                    System.out.println("Enter book ID to update");
                    int updateId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Enter new title");
                    String updatedTitle = scanner.nextLine();
                    System.out.println("Enter new author");
                    String updateAuthor = scanner.nextLine();
                    bookService.updateBook(updateId,updatedTitle, updateAuthor);
                    break;
                case 5:
                    bookService.saveToFile();
                    System.out.println("Goodbye");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice");
            }

        }
    }
}
