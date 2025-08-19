package Practical4;

import java.util.Scanner;

public class Practical4_1 {
    // MathQuiz.java
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double random1 = Math.random()*100;
        int random2 = (int) random1;

        double random3 = Math.random()*100;
        int random4 = (int) random3;

        System.out.println("what is "+ random2 + " + " +random4 + "?");
        int num = input.nextInt();
        System.out.println(random2 + " + " + random4 + " = " + num + " is " + (random2+random4==num) );

        System.out.println("What is " + random2 + " % " + random4 + "?");
        int num1 = input.nextInt();
        System.out.println(random2 + " % " + random4 + " = " + num1 + " is " + (random2 % random4 == num1));


        input.close();
    }
    
}
