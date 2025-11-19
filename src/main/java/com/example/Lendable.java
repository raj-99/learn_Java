package com.example;

public interface Lendable {
    public boolean lend(user user);
    void returnBook(user user);
    boolean isAvailable();
}
