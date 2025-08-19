package Practical4;

import java.util.Scanner;

public class Practical4_4{
    // MoneyChanger.java
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter 1 to convert BND to RM and 2 to convert RM to BND:");
        int choice = input.nextInt();

        System.out.print("Enter the amount to be converted: $");
        double amount = input.nextDouble();

        String result = (choice == 1)
            ? String.format("The change is %.2f ", amount * 3)
            : String.format("The change is %.2f ", amount / 3);

        System.out.println(result);

        input.close();
    }
}