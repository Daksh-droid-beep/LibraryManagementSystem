package main;

import model.*;
import service.*;
import util.InputHelper;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Library library = new Library();

        // Load previous data
        ArrayList<Book> loadedBooks = FileHandler.loadBooks();
        for (Book b : loadedBooks) {
            library.addBook(b);
        }

        //  START AUTO-SAVE THREAD
        AutoSaveThread autoSave = new AutoSaveThread(library.getBooks());
        autoSave.setDaemon(true); // runs in background
        autoSave.start();

        while (true) {
            System.out.println("\n1. Add Book\n2. View Books\n3. Issue Book\n4. Return Book\n5. Exit");

            int choice = InputHelper.getInt("Enter choice: ");

            switch (choice) {
                case 1:
                    int id = InputHelper.getInt("Enter ID: ");
                    String title = InputHelper.getString("Enter Title: ");
                    String author = InputHelper.getString("Enter Author: ");

                    library.addBook(new Book(id, title, author));
                    break;

                case 2:
                    library.displayBooks();
                    break;

                case 3:
                    library.issueBook(InputHelper.getInt("Enter Book ID: "));
                    break;

                case 4:
                    library.returnBook(InputHelper.getInt("Enter Book ID: "));
                    break;

                case 5:
                    FileHandler.saveBooks(library.getBooks());
                    System.out.println("Data saved. Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}