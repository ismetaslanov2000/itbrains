package org.example.shoppingCartSistemi;

public class Main {
    public static void main(String[] args) {
        Cart cart = new Cart();
        Product p1 = new Product("yag", 9);
        Product p2 = new Product("su", 2);
        Product p3 = new Product("cem", 4);
        cart.addProduct(p1);
        cart.addProduct(p2);
        cart.addProduct(p3);
        cart.showAllProducts();
        System.out.println("Umumi deyer: " + cart.calculateTotal());
    }
}
