package org.example.shoppingCartSistemi;

import java.util.ArrayList;

public class Cart {
    ArrayList<Product> products = new ArrayList<>();

    public void addProduct(Product p) {
        products.add(p);
        System.out.println(p.getName().toUpperCase() + " Mehsulu elave olundu");

    }

    public void removeProduct(String name) {


    }

    public double calculateTotal() {
        double sum=0;
        for (Product p:products){
           sum+= p.getPrice();

        }return sum;

    }
    public  void showAllProducts(){
        for (Product p:products){
            p.getInfo();
        }

    }

}
