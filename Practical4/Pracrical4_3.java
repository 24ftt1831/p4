package Practical4;

import java.util.Scanner;

public class Pracrical4_3 {
    // ReverseOfInteger.java
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.print("Enter an integer between 100 and 999: ");
    int num = input.nextInt();

    System.out.println("The reverse of " + num + " is " + (num % 10) + (num / 10) % 10 + (num / 100) );
    
    input.close();
    } 
}