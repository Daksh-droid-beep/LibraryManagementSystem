package service;

import model.Book;
import java.util.ArrayList;

public class AutoSaveThread extends Thread {

    private ArrayList<Book> books;

    public AutoSaveThread(ArrayList<Book> books) {
        this.books = books;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Thread.sleep(10000); // 10 seconds

                FileHandler.saveBooks(books);

            }
        } catch (InterruptedException e) {
            System.out.println("AutoSave stopped.");
        }
    }
}