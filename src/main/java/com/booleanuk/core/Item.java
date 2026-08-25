package com.booleanuk.core;

public class Item {
    private String title;
    private boolean onLoan = false;

    public Item (String title) {
        setTitle(title);
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }


    public boolean isOnLoan() {
        return this.onLoan;
    }

    public String checkIn() {
        if (!this.onLoan) {
            return "item is not currently on loan";
        }

        this.onLoan = false;
        return "item has been checked in";

    }

    public String checkOut() {
        if (this.isOnLoan()) {
            return "item is currently on loan";
        }

        this.onLoan = true;
        return "item has been checked out";
    }
}
