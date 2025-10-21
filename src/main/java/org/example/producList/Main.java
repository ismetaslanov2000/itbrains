package org.example.producList;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Product>products=new ArrayList<>();
        products.add(new Product("sokolad",5));
        products.add(new Product("yag",10));
        products.add(new Product("et",12));
        products.add(new Product("un",4));

        int umumi=0;

        for (Product p:products){
            p.getInfo();
            umumi+= p.price;
        }
        System.out.println("-----------------------------------");
        System.out.println("Umumi qiymet: "+ umumi);


    }
}
