package com.booleanuk.core;

public class Author {
    private String name;
    private String contactInformation;
    private String website;

    public Author(String name, String contactInformation, String website) {
        setName(name);
        setContactInformation(contactInformation);
        setWebsite(website);
    }

    public String getName() {
        return this.name;
    }

    public String getWebsite() {
        return this.website;
    }

    public String getContactInformation() {
        return this.contactInformation;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setContactInformation(String info) {
        this.contactInformation = info;
    }

    public void setWebsite(String website) {
        this.website = website;
    }
}
