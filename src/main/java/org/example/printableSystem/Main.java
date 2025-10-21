package org.example.printableSystem;

public class Main {
    public static void main(String[] args) {


        Book book = new Book("Atama mektub", "Frans Kafka");
        Magazine magazine = new Magazine("Moda", 2026);
        book.printInfo();
        magazine.printInfo();

    }

}
