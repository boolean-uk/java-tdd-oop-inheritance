package com.booleanuk.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class LibraryTest {

    @Test
    public void add_shouldAddItem_successfully() {
        Library library = new Library();
        Item item = new Item("King Arthur");

        library.add(item);

        Assertions.assertEquals(1, library.items.size());
    }

    @Test
    public void getItems_shouldGetAllItems_successfully() {
        Library library = new Library();
        Item item = new Item("King Arthur");
        Item item2 = new Item("King Arthur 2");

        library.add(item);
        library.add(item2);

        Assertions.assertEquals(2, library.items.size());
    }

    @Test
    public void checkInItem_ShouldBeAdded_success() {
        Library library = new Library();
        Item item = new Item("King Arthur");

        library.add(item);

        Assertions.assertEquals("item is not currently on loan", library.checkIn("King Arthur"));
    }

    @Test
    public void checkOutItem_ShouldBeCheckedOut_success() {
        Library library = new Library();
        Item item = new Item("King Arthur");

        library.add(item);

        Assertions.assertEquals("item has been checked out", library.checkOut("King Arthur"));
    }
}
