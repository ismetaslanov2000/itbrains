package org.example.calculatorSystem;

public class Main {
    public static void main(String[] args) {
        Calculator calculator=new Calculator();
        System.out.println("Normal; " + calculator.add(4,5));
        System.out.println("Overload; " + calculator.add(9,2));
        System.out.println("Overload; " + calculator.add(4,5,7));
        System.out.println("--------------------------- ");

        ScientificCalculator scientificCalculator = new ScientificCalculator();
        System.out.println("Override: " + scientificCalculator.add(5,8));



    }
}
