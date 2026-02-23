package org.example.models;

public class Link {

    private int id;
    private String original;
    private String shortLink;

    public Link(int id, String original, String shortLink) {
        this.id = id;
        this.original = original;
        this.shortLink = shortLink;
    }

    public String getOriginal() {
        return original;
    }

    public String getShortLink() {
        return shortLink;
    }

    public int getId() {
        return id;
    }
}
