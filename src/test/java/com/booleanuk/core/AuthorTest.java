package com.booleanuk.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AuthorTest {

    Author a;
    @BeforeEach
    public  void makeAuthor() {
        a = new Author("Dave", "123", "davewrites.com");
    }

    @Test
    public void shouldGetName() {
        Assertions.assertEquals("Dave", a.getName());

    }

    @Test
    public void shouldGetContactInfo() {
        Assertions.assertEquals("123", a.getContactInfo());

    }

    @Test
    public void shouldGetWebsite() {
        Assertions.assertEquals("davewrites.com", a.getWebsite());

    }
}
