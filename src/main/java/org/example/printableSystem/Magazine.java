package org.example.printableSystem;

public class Magazine implements Printable {
    String name;
    int year;
    public Magazine(String name, int year) {
        this.name = name;
        this.year = year;
    }

    @Override
    public void printInfo() {
        System.out.println("Name: " + name + ", Year: "+year );

    }
}
