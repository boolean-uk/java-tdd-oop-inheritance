package com.booleanuk.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ItemTest {

    Item item;

    @BeforeEach
    public void init() {
        this.item = new Item("King Arthur");
    }

    @Test
    public void testItemInitialization() {
        Assertions.assertEquals("King Arthur", this.item.getTitle());
        Assertions.assertFalse(this.item.isOnLoan());
    }

    @Test
    public void testSetTitle() {
        this.item.setTitle("Clean Code");
        Assertions.assertEquals("Clean Code", this.item.getTitle());
    }

    @Test
    public void testCheckOutSuccess() {
        String result = this.item.checkOut();

        Assertions.assertEquals("item has been checked out", result);
        Assertions.assertTrue(this.item.isOnLoan());
    }

    @Test
    public void testCheckOutAlreadyOnLoan() {
        this.item.checkOut();

        String result = this.item.checkOut();

        Assertions.assertEquals("item is currently on loan", result);
        Assertions.assertTrue(this.item.isOnLoan());
    }

    @Test
    public void testCheckInSuccess() {
        this.item.checkOut();

        String result = this.item.checkIn();

        Assertions.assertEquals("item has been checked in", result);
        Assertions.assertFalse(this.item.isOnLoan());
    }

    @Test
    public void testCheckInNotOnLoan() {
        String result = this.item.checkIn();

        Assertions.assertEquals("item is not currently on loan", result);
        Assertions.assertFalse(this.item.isOnLoan());
    }
}
