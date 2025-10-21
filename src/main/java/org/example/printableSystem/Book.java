package org.example.printableSystem;

public class Book implements Printable {
    String title;
    String author;

    public Book(String title, String author) {
        this.title = title;
        this.author= author;
    }

    @Override
    public void printInfo() {
        System.out.println("Name: " + title + ", Author: "+author );

    }
}
