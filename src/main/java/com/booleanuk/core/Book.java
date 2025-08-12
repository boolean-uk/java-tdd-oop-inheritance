package com.booleanuk.core;

public class Book extends Item {

    private Author author;

    public Book(String title, Author author) {
        super(title);
        this.author = author;
    }

    Author getAuthor() {
        return this.author;
    }
}
