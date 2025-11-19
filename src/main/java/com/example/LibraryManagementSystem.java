package com.example;

import java.util.ArrayList;
import java.util.List;

public class LibraryManagementSystem {
    List<Book> books;
    List<user> users;

    public LibraryManagementSystem(){
        this.books = new ArrayList<>();
        this.users = new ArrayList<>();
    }

    public void addBook(Book book){
        books.add(book);
    }

    public void registerUser(user user){
        users.add(user);
    }

    public List<Book> searchBooks(String title){
        List<Book> result = new ArrayList<>();
        for(Book book : books){
            if(book.getTitle().contains(title)){
                result.add(book);
            }
        }
        return result;
    }

    public List<Book> searchBooks(String criteria, String type){
        //implement
        return null;
    }

    // Method available for All. 
    public boolean returnBook(Book book, user user){
        Book existingBook = searchBooks(book.getTitle()).get(0);
        existingBook.returnBook(user);
        return true;
    }
}
