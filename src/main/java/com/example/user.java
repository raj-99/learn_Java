package com.example;

public abstract class user {
    private static int idCounter = 0;
    private final String userId;
    private String name;
    private String contactInfo;
    private static int totalUsers = 0;

    public static final String generateUniqueId(){
        return String.valueOf(++idCounter);
    }

    public user(){
        this.userId = generateUniqueId();
        user.totalUsers++;
    }

    //parameterized constructor
    public user(String name, String contactInfo){
        this.userId = generateUniqueId();
        this.name = name;
        this.contactInfo = contactInfo;
        user.totalUsers++;
    }

    //copy constructor --- shallow copy
    public user(user other){
        this.userId = other.userId;
        this.name = other.name;
        this.contactInfo = other.contactInfo;
        user.totalUsers++;
    }

    public String getContactInfo(){
        return this.contactInfo;
    }

    public void setContactInfo(String contactInfo){
        this.contactInfo = contactInfo;
    }

    public String getUserId(){
        return this.userId;
    }
    public int getTotalUsers(){
        return user.totalUsers;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    //abstract method
    public abstract void displayDashboard();
    public abstract boolean canBorrowBooks();

}
