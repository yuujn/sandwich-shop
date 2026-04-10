package com.pluralsight;

import java.util.Scanner;

public class SandwichShop {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Please choose your sandwich.");
        System.out.println("  (1) $5.45 - Regular");
        System.out.println("  (2) %8.95 - Large");
        System.out.print("Choose: ");
        int choice = scan.nextInt();
        double sandwichPrice;
        if (choice == 1) {
            sandwichPrice = 5.45;
        } else if (choice == 2) {
            sandwichPrice = 8.95;
        } else {
            System.out.println("Chose a sandwich that doesn't exist.");
            return;
        }

        System.out.print("Do you want a loaded sandwich? (yes/no): ");
        String loadedChoice = scan.next();
        boolean isLoaded;
        if (loadedChoice.equals("yes")) {
            isLoaded = true;
        } else if (loadedChoice.equals("no")) {
            isLoaded = false;
        } else {
            System.out.println("Didn't say yes or no.");
            return;
        }

        if (isLoaded) {
            if (choice == 1) {
                sandwichPrice += 1.;
            } else {
                sandwichPrice += 1.75;
            }
        }

        System.out.print("Please enter your age: ");
        int age = scan.nextInt();

        if (age <= 17) {
            System.out.printf("Cost of sandwich: %.2f", sandwichPrice * .9);
        } else if (age >= 65) {
            System.out.printf("Cost of sandwich: %.2f", sandwichPrice * .8);
        } else {
            System.out.printf("Cost of sandwich: %.2f", sandwichPrice);
        }
    }
}
