
package org.example;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        TriangleNumberCalculator calculator = new TriangleNumberCalculator();
        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to the Triangle Number Calculator");
        System.out.print("Please enter n: ");
        int n = input.nextInt();
        System.out.print("Please enter m: ");
        int m = input.nextInt();

        System.out.println("The value of n is: " + calculator.value(n));
        System.out.println("The Sum of n and m is: " + calculator.add(n, m));
        System.out.println("The Difference of (n - m) is: " + calculator.subtract(n, m));

        input.close();
    }
}