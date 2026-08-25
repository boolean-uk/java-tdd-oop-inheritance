package com.booleanuk.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ArticleTest {

    Author author;

    @BeforeEach
    public void init() {
        Author author = new Author("Stephen King", "077 2245 003", "https://google.se");
    }

    @Test
    public void shouldCheckOutIfAvailable() {
        Article article = new Article("Animal Kingdom", this.author);
        Assertions.assertEquals("item has been checked out", article.checkOut());
    }

    @Test
    public void shouldDeclineIfNotAvailableToCheckout() {
        Article article = new Article("Animal Kingdom", this.author);
        article.checkOut();

        Assertions.assertEquals("item is currently on loan", article.checkOut());
    }

    @Test
    public void shouldCheckInIfOnLoan() {
        Article article = new Article("Animal Kingdom", this.author);
        article.checkOut();

        Assertions.assertEquals("item has been checked in", article.checkIn());
    }

    @Test
    public void shouldDeclineCheckInIfNotOnLoan() {
        Article article = new Article("Animal Kingdom", this.author);

        Assertions.assertEquals("item is not currently on loan", article.checkIn());
    }
}
