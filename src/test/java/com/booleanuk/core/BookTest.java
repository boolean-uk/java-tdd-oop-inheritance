package com.booleanuk.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BookTest {

    Author a;
    @BeforeEach
    public  void makeAuthor() {
        a = new Author("Dave", " ", " ");
    }

    @Test
    public void shouldCheckOutIfAvailable() {
        Item book = new Book("JUnit Rocks", a);
        Assertions.assertEquals("item has been checked out", book.checkOut());
    }

    @Test
    public void shouldDeclineIfNotAvailableToCheckout() {
        Item book = new Book("JUnit Rocks", a);
        book.checkOut();

        Assertions.assertEquals("item is currently on loan", book.checkOut());
    }

    @Test
    public void shouldCheckInIfOnLoan() {
        Item book = new Book("JUnit Rocks", a);
        book.checkOut();

        Assertions.assertEquals("item has been checked in", book.checkIn());
    }

    @Test
    public void shouldDeclineCheckInIfNotOnLoan() {
        Item book = new Book("JUnit Rocks", a);

        Assertions.assertEquals("item is not currently on loan", book.checkIn());
    }
}
