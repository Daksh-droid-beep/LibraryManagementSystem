package model;

public abstract class User {
    //define user data
    protected String name;
    protected int userId;
    //initialize user data
    public User(String name, int userId) {
        this.name = name;
        this.userId = userId;
    }

    public abstract void menu();
}