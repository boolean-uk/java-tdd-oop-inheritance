package com.booleanuk.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BookTest {
    Author author;

    @BeforeEach
    public void init() {
        this.author = new Author("Stephen King", "077 2245 003", "https://google.se");
    }

    @Test
    public void shouldCheckOutIfAvailable() {
        Book book = new Book("Animal Kingdom", this.author);
        Assertions.assertEquals("item has been checked out", book.checkOut());
    }

    @Test
    public void shouldDeclineIfNotAvailableToCheckout() {
        Book book = new Book("Animal Kingdom", this.author);
        book.checkOut();

        Assertions.assertEquals("item is currently on loan", book.checkOut());
    }

    @Test
    public void shouldCheckInIfOnLoan() {
        Book book = new Book("JUnit Rocks", this.author);
        book.checkOut();

        Assertions.assertEquals("item has been checked in", book.checkIn());
    }

    @Test
    public void shouldDeclineCheckInIfNotOnLoan() {
        Book book = new Book("Animal Kingdom", this.author);

        Assertions.assertEquals("item is not currently on loan", book.checkIn());
    }

    @Test
    public void shouldReturnAuthor() {
        Book book = new Book("Animal Kingdom", this.author);

        Assertions.assertEquals("Stephen King", book.getAuthor().name);
    }
}
