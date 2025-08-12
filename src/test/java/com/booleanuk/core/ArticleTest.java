package com.booleanuk.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ArticleTest {

    Author a;
    @BeforeEach
    public  void makeAuthor() {
        a = new Author("Dave", " ", " ");
    }

    @Test
    public void shouldCheckOutIfAvailable() {
        Item article = new Article("JUnit Rocks", a);
        Assertions.assertEquals("item has been checked out", article.checkOut());
    }

    @Test
    public void shouldDeclineIfNotAvailableToCheckout() {
        Item article = new Article("JUnit Rocks", a);
        article.checkOut();

        Assertions.assertEquals("item is currently on loan", article.checkOut());
    }

    @Test
    public void shouldCheckInIfOnLoan() {
        Item article = new Article("JUnit Rocks", a);
        article.checkOut();

        Assertions.assertEquals("item has been checked in", article.checkIn());
    }

    @Test
    public void shouldDeclineCheckInIfNotOnLoan() {
        Item article = new Article("JUnit Rocks", a);

        Assertions.assertEquals("item is not currently on loan", article.checkIn());
    }
}
