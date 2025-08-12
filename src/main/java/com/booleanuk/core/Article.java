package com.booleanuk.core;

public class Article extends Item {

    private Author author;

    public Article(String title, Author author) {
        super(title);
        this.author = author;
    }

    Author getAuthor() {
        return this.author;
    }
}
