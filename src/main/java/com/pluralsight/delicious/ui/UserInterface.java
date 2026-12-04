package com.pluralsight.delicious.ui;

import com.pluralsight.delicious.model.Chips;
import com.pluralsight.delicious.model.Order;

import java.util.Scanner;

public class UserInterface { static final Scanner scanner = new Scanner(System.in);

//    {
//        runHomeScreen();
//    }

    public static void runHomeScreen() {
        int userChoice;

        System.out.println("WELCOME TO DELI-CIOUS");

        try {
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
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

//    private static void addNewWorkout() {
//
//        System.out.println("Enter the name of the workout: ");
//        String workoutName = scanner.nextLine().trim();
//
//        System.out.println("Enter the workout type: ");
//        String workoutType = scanner.nextLine().trim();
//
//        System.out.println("Enter the duration in minutes: ");
//        String durationInMinutes = scanner.nextLine().trim();
//        int workoutDuration = Integer.parseInt(durationInMinutes);
//
//        System.out.printf("Workout information:%n - Name: %s%n - Type: %s%n - Duration: %d minutes", workoutName, workoutType, workoutDuration);
//
//        pressEnterToContinue();
//    }

//    private static void runWorkoutScreen() {
//        String userChoice;
//
//        do {
//
//            System.out.println("""
//                    VIEW WORKOUTS
//                    (A) View All Workouts
//                    (Q) View Workouts Under 30 Minutes
//                    (F) View Favorite Workouts
//                    (S) Search Workouts
//                    (H) Return to Home Screen
//
//                    Enter your selection:
//                    """);
//            userChoice = scanner.nextLine().trim().toLowerCase();
//
//            switch (userChoice) {
//                case "a" -> System.out.println("TODO: viewAllWorkouts()");
//                case "q" -> System.out.println("TODO: viewQuickWOrkouts()");
//                case "f" -> System.out.println("TODO: viewFavoriteWorkouts()");
//                case "s" -> runSearchScreen();
//                case "h" -> System.out.println("Returning to home screen...");
//                default -> System.out.println("Invalid input. Please make a selection from the options listed above.");
//            }
//
//        } while (!userChoice.equals("h"));
//    }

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




