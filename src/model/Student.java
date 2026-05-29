package model;

public class Student extends User {

    public Student(String name, int userId) {
        super(name, userId);
    }

    @Override
    public void menu() {
        System.out.println("Student Menu:");
        System.out.println("1. View Books");
        System.out.println("2. Issue Book");
        System.out.println("3. Return Book");
    }
}