package com.booleanuk.core;

import java.util.ArrayList;
import java.util.List;

public class Library {
    List<Item> items;

    public Library() {
        this.items = new ArrayList<>();
    }

    public void add(Item item) {
        this.items.add(item);
    }

    public String checkIn(String title) {
        List<Item> filtered = this.items.stream()
                .filter(item -> item.getTitle().equals(title))
                .toList();

        if (items.isEmpty()) {
            return "item is not part of the library's collection";
        }

        return filtered.getFirst().checkIn();
    }

    public String checkOut(String title) {
        List<Item> filtered = this.items.stream()
                .filter(item -> item.getTitle().equals(title))
                .toList();

        if (items.isEmpty()) {
            return "item is not part of the library's collection";
        }

        return filtered.getFirst().checkOut();
    }

    public List<Item> getItems() {
        return this.items;
    }
}
