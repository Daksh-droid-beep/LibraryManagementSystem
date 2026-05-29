package service;

import model.Book;
import java.io.*;
import java.util.ArrayList;

public class FileHandler {

    public static void saveBooks(ArrayList<Book> books) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("data/books.txt"));

            for (Book b : books) {
                bw.write(b.getId() + "," + b.getTitle() + "," + b.getAuthor() + "," + b.isIssued());
                bw.newLine();
            }

            bw.close();
        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }

    public static ArrayList<Book> loadBooks() {
        ArrayList<Book> books = new ArrayList<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader("data/books.txt"));
            String line;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                Book b = new Book(
                        Integer.parseInt(parts[0]),
                        parts[1],
                        parts[2]
                );
                b.setIssued(Boolean.parseBoolean(parts[3]));
                books.add(b);
            }

            br.close();
        } catch (IOException e) {
            System.out.println("No previous data found.");
        }

        return books;
    }
}