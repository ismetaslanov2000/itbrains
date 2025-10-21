package org.example.producList;

public class Product {
    String name;
    int price;

    public Product(String name, int price) {
        this.name = name;
        this.price = price;
    }

    public  void getInfo(){
        System.out.println("Mehsul:  " +
                "Adi: " +name + ", Qiymeti: " + price) ;
    }

    }

