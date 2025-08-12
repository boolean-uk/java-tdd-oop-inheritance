package com.booleanuk.core;

public class Author {

    private String name;
    private String contactInfo;
    private String website;

    public Author(String name, String contactInfo, String website) {
        this.name = name;
        this.contactInfo = contactInfo;
        this.website = website;
    }

    String getName() {
        return this.name;
    }

    String getContactInfo() {
        return this.contactInfo;
    }

    String getWebsite() {
        return this.website;
    }
}
