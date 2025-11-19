package com.example;

public class Member extends user {
    private int borrowedBooksCount;
    private final static int MAX_BORROW_LIMIT = 5;

    public Member(){
        super();
        this.borrowedBooksCount = 0;
    }

    public Member(String name, String contactInfo){
        super(name, contactInfo);
        this.borrowedBooksCount = 0;
    }

    @Override
    public void displayDashboard(){
        System.out.println("Member Dashboard: " + this.getUserId());
        System.out.println("Books Borrowed: " + this.borrowedBooksCount);
    }

    @Override
    public boolean canBorrowBooks(){
        //borrowedBooksCount++; -- separate function needed
        return borrowedBooksCount < MAX_BORROW_LIMIT;
    }





}
