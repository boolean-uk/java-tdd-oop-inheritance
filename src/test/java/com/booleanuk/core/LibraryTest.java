package com.booleanuk.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class LibraryTest {

    Author a;
    @BeforeEach
    public  void makeAuthor() {
        a = new Author("Dave", " ", " ");
    }

    @Test
    public void shouldGetAuthor() {
        Library lib = new Library();
        Book book = new Book("Abc", a);
        lib.addToStock(book);
        Assertions.assertEquals(a, book.getAuthor());
    }

    @Test
    public void shouldAddToStock() {
        Library lib = new Library();
        Item book = new Book("Abc", a);
        lib.addToStock(book);
        Assertions.assertTrue(lib.items.contains(book));
    }

    @Test
    public void shouldCheckOutItem() {
        Library lib = new Library();
        Item article = new Article("Abc", a);
        lib.addToStock(article);
        lib.checkOut("Abc");
        Assertions.assertEquals(article.checkOut(), lib.checkOut("Abc"));
    }

    @Test
    public void shouldCheckInItem() {
        Library lib = new Library();
        Item article = new Article("Abc", a);
        lib.addToStock(article);
        lib.checkIn("Abc");
        Assertions.assertEquals(article.checkIn(), lib.checkIn("Abc"));
    }

    @Test
    public void shouldNotCheckOutItem() {
        Library lib = new Library();
        Item np = new Newspaper("Abc");
        lib.addToStock(np);
        lib.checkOut("Abc");
        Assertions.assertEquals("newspapers are not available for loan", lib.checkOut("Abc"));
    }

    @Test
    public void shouldNotCheckInItem() {
        Library lib = new Library();
        Item np = new Newspaper("Abc");
        lib.addToStock(np);
        lib.checkIn("Abc");
        Assertions.assertEquals("newspapers are not available for loan", lib.checkIn("Abc"));
    }
}
