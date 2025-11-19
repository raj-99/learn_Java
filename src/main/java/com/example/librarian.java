package com.example;

public class librarian extends user {
    private String employeeNumber;

    //constructor
    public librarian(String name, String contactInfo, String employeeNumber){
        super(name, contactInfo);
        this.employeeNumber = employeeNumber;
    }

    @Override
    public void displayDashboard(){
        System.out.println("LIBRARIAN DASHBOARD: " + this.getUserId());
        System.out.println("Employee Number: " + employeeNumber);
    }

    @Override
    public boolean canBorrowBooks(){
        return true;
    }

    //specific behaviours for librarian
    public void addNewBook(Book book){
        //Adds a new book
    }

    public void removeBook(Book book){
        //Removes a book which is already present
    }
}
