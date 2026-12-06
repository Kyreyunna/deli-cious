package com.pluralsight.delicious.ui;

import com.pluralsight.delicious.model.*;

import java.util.List;
import java.util.Scanner;

public class UserInterface {
    static final Scanner scanner = new Scanner(System.in);

    private static final List<String> MEATS= List.of("Steak", "Ham", "Salami", "Roast beef", "Chicken", "Bacon");
    private static final List<String> CHEESES= List.of("American", "Provolone", "Cheddar", "Swiss");
    private static final List<String> REGULAR_TOPPINGS= List.of("Lettuce", "Peppers", "Onions", "Tomatoes", "Jalapenos", "Cucumbers", "Pickles", "Guacamole", "Mushrooms");
    private static final List<String> SAUCES= List.of("Mayo", "Mustard", "Ketchup", "Italian", "Thousand Island", "Vinaigrette");
    private static final List<String> SIDES= List.of("Au jus", "Sauce");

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

    // asks until the user types a whole number from low to high
// every numbered question calls this, so the range check only has to be fixed in one place
    private static int promptForChoice(String prompt, int low, int high) {
        while (true) {
            int choice = promptForInt(prompt);
            if (choice >= low && choice <= high) {
                return choice;
            }
            System.out.println("Please choose a number from " + low + " to " + high + ".");
        }
    }


    public static void runHomeScreen() {

        int userChoice;

        System.out.println("WELCOME TO DELI-CIOUS");


        do {

            System.out.println("1) New order\n0) Exit");

            userChoice = promptForInt("Enter your selection: ");//removed toLowercase and trim

            switch (userChoice) {
                case 1 -> runOrderScreen();
                case 0 -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid input. Please choose from one of the options listed above.");
            }

        } while (userChoice != 0);//removed string

    }

    public static void runOrderScreen() {
        Order order = new Order();
        int userChoice;


        do {
            displayOrder(order);
            System.out.println(" 1) Add Sandwich 2) Add Drink 3) Add Chips 4) Checkout 0) Cancel Order");

            userChoice = promptForInt("Enter your selection: ");

            switch (userChoice) {
                case 1 -> System.out.println("TODO: Add Sandwich");
                case 2 -> addDrink(order);
                case 3 -> {
//              In Add Chips, turn the number into a Chips with that type and add it to the order.
                    //instead I should use a method here for adding chips to an order
                    addChips(order);
                }
                case 4 -> checkout(order);
                case 0 -> System.out.println("Returning to Home Screen...");
                default -> System.out.println("Invalid input. Please choose from one of the options listed above.");
            }
        } while (userChoice != 0);
    }

    private static void addChips(Order order) {
        int chipChoice = promptForChoice(
                "Add Chips: Choose a chip type\n 1) Cheeto Puffs   2) Chocolate Turtle   3) Shrimp\n", 1, 3);

        String chipType = null;
        switch (chipChoice) {
            case 1 -> chipType = "Cheeto Puffs";
            case 2 -> chipType = "Chocolate Turtle";
            case 3 -> chipType = "Shrimp";
        }

        order.add(new Chips(chipType));
    }

    private static void addDrink(Order order) {
        int flavorChoice = promptForChoice(
                "Add Drink: Choose a drink flavor\n 1) Melon soda   2) Lychee soda   3) Strawberry soda\n", 1, 3);

        String drinkFlavor = null;
        switch (flavorChoice) {
            case 1 -> drinkFlavor = "Melon soda";
            case 2 -> drinkFlavor = "Lychee soda";
            case 3 -> drinkFlavor = "Strawberry soda";
        }

        int sizeChoice = promptForChoice(
                "Add Drink: Choose a drink size\n 1) Large   2) Medium   3) Small\n", 1, 3);

        String drinkSize = null;
        switch (sizeChoice) {
            case 1 -> drinkSize = "Large";
            case 2 -> drinkSize = "Medium";
            case 3 -> drinkSize = "Small";
        }

        order.add(new Drink(drinkSize, drinkFlavor));
    }

    private static void addSandwich(Order order) {
        int breadChoice = promptForChoice("Add Sandwich: Choose a bread\n 1)White   2) Wheat   3) Rye   4)Wrap \n", 1, 4);

        String bread = null;
        //The switch stores the choice
        switch (breadChoice) {
            case 1 -> bread = "White";
            case 2 -> bread = "Wheat";
            case 3 -> bread = "Rye";
            case 4 -> bread = "Wrap";
        }

        int sizeChoice = promptForChoice("Add Sandwich: Choose a size\n 1)4 inch   2) 8 inch   3) 12 inch\n", 1, 3);
        int size = 0;
        //The switch stores the choice
        switch (sizeChoice) {
            case 1 -> size = 4;
            case 2 -> size = 8;
            case 3 -> size = 12;
        }

        order.add(new Sandwich(bread, size));
    }


    private static void checkout(Order order) {
        displayOrder(order);
// As a customer, I want to checkout so that I can then see the items in the current order.
// asks would you like to pay and receive receipt or cancel order
        int choiceCheckout = promptForInt("Checkout: would you like to pay and receive receipt or cancel order?\n 1)Pay 2)Cancel Order\n");
//    String choiceCheckout = null;
        switch (choiceCheckout) {
            case 1 -> System.out.println("TODO: save receipt");
            case 2 -> System.out.println("Order cancelled");
            default -> System.out.println("Invalid input. Please choose from the options");
        }
    }

    private static void displayOrder(Order order) {
        System.out.println("---Your Order---");
//loops through items and for each item it shows the description and the price
        for (Item item : order.getItems()) {
            System.out.println(item.getDescription() + " $" + item.getPrice());
            System.out.println("Total: $" + order.getTotal());
        }
    }
}


//    private static void pressEnterToContinue() {
//        System.out.println();
//        System.out.println("Press enter to return to the menu...");
//        App.scanner.nextLine();
//    }






