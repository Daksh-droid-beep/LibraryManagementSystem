package service;

import model.Book;
import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully.");
    }

    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (Book b : books) {
            b.displayBook();
        }
    }

    public Book searchBook(int id) {
        for (Book b : books) {
            if (b.getId() == id) return b;
        }
        return null;
    }

    public void issueBook(int id) {
        Book b = searchBook(id);
        if (b != null && !b.isIssued()) {
            b.setIssued(true);
            System.out.println("Book issued.");
        } else {
            System.out.println("Book not available.");
        }
    }

    public void returnBook(int id) {
        Book b = searchBook(id);
        if (b != null && b.isIssued()) {
            b.setIssued(false);
            System.out.println("Book returned.");
        } else {
            System.out.println("Invalid return.");
        }
    }

    public ArrayList<Book> getBooks() {
        return books;
    }
}