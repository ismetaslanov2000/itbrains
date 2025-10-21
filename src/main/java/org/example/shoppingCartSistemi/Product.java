package org.example.shoppingCartSistemi;

public class Product {
    String name;
    double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
   public void getInfo(){
       System.out.println("Mehsul: "+ getName()+ " qiymet: "+ getPrice());

    }
}
