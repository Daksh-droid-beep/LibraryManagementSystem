package model;

public class Admin extends User {

    public Admin(String name, int userId) {
        super(name, userId);
    }

    @Override
    public void menu() {
        System.out.println("Admin Menu:");
        System.out.println("1. Add Book");
        System.out.println("2. View Books");
    }
}