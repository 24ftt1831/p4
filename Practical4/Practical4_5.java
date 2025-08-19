package Practical4;

import java.util.Scanner;

public class Practical4_5 {
    // PriceComparison.java
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the price of the 1st package: $");
        double price1 = input.nextDouble();
        System.out.print("Enter the weight of the 1st package in grams: ");
        double weight1 = input.nextDouble();

        System.out.print("Enter the price of the 2nd package: $");
        double price2 = input.nextDouble();
        System.out.print("Enter the weight of the 2nd package in grams: ");
        double weight2 = input.nextDouble();

        double value1 = price1 / weight1;
        double value2 = price2 / weight2;

        String result = (value1 < value2)
            ? "It is worth to buy the 1st package."
            : "It is worth to buy the 2nd package.";

        System.out.println(result);

        input.close();
    }
}