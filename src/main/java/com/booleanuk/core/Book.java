package com.booleanuk.core;

public class Book extends Item {
    public Author author;

    public Book(String title, Author author) {
        super(title);
        this.author = author;
    }

    public Author getAuthor() {
        return this.author;
    }
}
