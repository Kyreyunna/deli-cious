package com.pluralsight.delicious.ui;

import com.pluralsight.delicious.model.Chips;
import com.pluralsight.delicious.model.Drink;
import com.pluralsight.delicious.model.Item;
import com.pluralsight.delicious.model.Order;

import java.util.List;
import java.util.Scanner;

public class UserInterface { static final Scanner scanner = new Scanner(System.in);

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
        } while (userChoice!=0);
    }

    private static void addChips(Order order){
        int userChoiceChips=promptForInt("Add Chips: Choose a chip type\n 1) Cheeto Puffs   2) Chocolate Turtle   3) Shrimp\n");
        String chipType = null;
        //The switch stores the choice
        switch(userChoiceChips){
            case 1 -> chipType = "Cheeto Puffs";
            case 2 -> chipType = "Chocolate Turtle";
            case 3 -> chipType = "Shrimp";
            default -> System.out.println("Please choose a chip type from the options");
        }
        if(chipType!= null){
//  puts the choice into the chips item and puts the chips item into the order
        order.add(new Chips(chipType));
        }
    }

    private static void addDrink(Order order){
        int choiceDrink=promptForInt("Add Drink: Choose a drink flavor\n 1) Melon soda   2) Lychee soda    3) Strawberry soda\n");
        String drinkFlavor = null;
        //The switch stores the choice
        switch(choiceDrink){
            case 1 -> drinkFlavor = "Melon soda";
            case 2 -> drinkFlavor = "Lychee soda";
            case 3 -> drinkFlavor = "Strawberry soda";
            default -> System.out.println("Please choose a drink flavor from the options");
        }

        int userChoiceChips=promptForInt("Add Drink: Choose a drink size\n 1) Large   2) Medium   3) Small\n");
        String drinkSize = null;
        //The switch stores the choice
        switch(userChoiceChips){
            case 1 -> drinkSize = "Large";
            case 2 -> drinkSize = "Medium";
            case 3 -> drinkSize = "Small";
            default -> System.out.println("Please choose a drink size from the options");
        }
        if(drinkSize!= null&&drinkFlavor!= null){
//  puts the choice into the drink item and puts the drink item into the order
            order.add(new Drink(drinkSize,drinkFlavor));
        }

    }

//    private static void addSandwich(Order order){
//        int choiceDrink=promptForInt("Add Drink: Choose a drink flavor");
//        System.out.println("1) Melon soda   2) Lychee soda    3) Strawberry soda");
//        String drinkFlavor = null;
//        //The switch stores the choice
//        switch(choiceDrink){
//            case 1 -> drinkFlavor = "Melon soda";
//            case 2 -> drinkFlavor = "Lychee soda";
//            case 3 -> drinkFlavor = "Strawberry soda";
//            default -> System.out.println("Please choose a drink flavor from the options");
//        }
//
//        int userChoiceChips=promptForInt("Add Drink: Choose a drink size");
//        System.out.println("1) Large   2) Medium   3) Small");
//        String drinkSize = null;
//        //The switch stores the choice
//        switch(userChoiceChips){
//            case 1 -> drinkSize = "Large";
//            case 2 -> drinkSize = "Medium";
//            case 3 -> drinkSize = "Small";
//            default -> System.out.println("Please choose a drink size from the options");
//        }
//        if(drinkSize!= null&&drinkFlavor!= null){
////  puts the choice into the drink item and puts the drink item into the order
//            order.add(new Drink(drinkSize,drinkFlavor));
//        }
//
//    }

private static void checkout(Order order) {
    displayOrder(order);
// As a customer, I want to checkout so that I can then see the items in the current order.
// asks would you like to pay and receive receipt or cancel order
int choiceCheckout=promptForInt("Checkout: would you like to pay and receive receipt or cancel order?\n 1)Pay 2)Cancel Order\n");
//    String choiceCheckout = null;
    switch (choiceCheckout){
        case 1-> System.out.println("TODO: save receipt");
        case 2-> System.out.println("Order cancelled");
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

//    private static void pressEnterToContinue() {
//        System.out.println();
//        System.out.println("Press enter to return to the menu...");
//        App.scanner.nextLine();
//    }
}




