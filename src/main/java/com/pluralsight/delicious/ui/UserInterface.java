package com.pluralsight.delicious.ui;

import com.pluralsight.delicious.model.Chips;
import com.pluralsight.delicious.model.Order;

import java.util.Scanner;

public class UserInterface { static final Scanner scanner = new Scanner(System.in);

//    {
//        runHomeScreen();
//    }

    // asks until the user types a whole number
    private static int promptForInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                // return leaves the method, so it leaves the loop too
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number, like 12.");
            }
        }
    }


    public static void runHomeScreen() {

        int userChoice;

        System.out.println("WELCOME TO DELI-CIOUS");


            do {

                System.out.println("""
                        1) New order
                        0) Exit
                        
                        Enter your selection:
                        """);

                userChoice = scanner.nextInt();//removed toLowercase and trim

                switch (userChoice) {
                    case 1 -> runOrderScreen();
                    case 0 -> System.out.println("Goodbye!");
                    default -> System.out.println("Invalid input. Please choose from one of the options listed above.");
                }

            } while (userChoice != 0);//removed string

    }

    public static void runOrderScreen() {
        int userChoice;

        do {

            System.out.println("""
                    
                    1) Add Sandwich
                    2) Add Drink
                    3) Add Chips
                    4) Checkout
                    0) Cancel Order
                    
                    Enter your selection:
                    """);

            userChoice = scanner.nextInt();

            switch (userChoice) {
                case 1 -> System.out.println("TODO: Add Sandwich");
                case 2 -> System.out.println("Add Drink: Select size and flavor");
                case 3 -> {
                    System.out.println("Add Chips: select chip type\n 1) Cheeto Puffs   2) Chocolate Turtle   3) Shrimp");
                    userChoice = scanner.nextInt();
                    if(userChoice==3){


                    }
                }
                case 4 -> System.out.println("TODO: Checkout");
                case 0 -> System.out.println("Returning to Home Screen...");
            }
        } while (userChoice!=0);
    }

//    private static void pressEnterToContinue() {
//        System.out.println();
//        System.out.println("Press enter to return to the menu...");
//        App.scanner.nextLine();
//    }
}




