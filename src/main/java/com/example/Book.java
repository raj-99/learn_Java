package com.example;

public abstract class Book implements Lendable {
    protected String isbn;
    protected String title;
    protected String author;
    protected boolean isAvailable;
    protected BookType bookType;

    // Default constructor
    public Book() {
        this.isAvailable = true;
        this.bookType = BookType.COMEDY;
    }

    // Parameterized constructor
    public Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
        this.bookType = BookType.COMEDY; // Setting some value here.
    }

    // Copy constructor
    public Book(Book other) {
        this.isbn = other.isbn;
        this.title = other.title;
        this.author = other.author;
        this.isAvailable = other.isAvailable;
        this.bookType = other.bookType;
    }

    @Override
    public boolean lend(user user) {
        if(this.isAvailable && user.canBorrowBooks()){
            this.isAvailable = false;
            System.out.println("This book has been lended to user: " + user.getName() + " ; Marking this book as Unavailable now.");
            //user.borrowedBooksCount++;
            return true;
        }
        System.out.println("This book is currently unavailable.");
        return false;
    }

    public void returnBook(user user){
        System.out.println("Marking book " + title +" as available now.");
        this.isAvailable = true;
        //user.borrowedBooksCount--;
    }

    public boolean isAvailable(){
        return this.isAvailable;
    }

    public abstract void displayBookDetails();

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

}
