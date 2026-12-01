package org.example;

import java.util.List;
import java.util.Scanner;

// The console screens. This class only asks questions and prints things;
// all the real work (prices, rules, saving) lives in the other classes.
public class UserInterface {
    private final Scanner scanner = new Scanner(System.in);
    private final ReceiptWriter receiptWriter = new ReceiptWriter();
    private Order currentOrder;

    // ========================================================
    // PART 1: start, home screen, order screen
    // ========================================================

    public void start() {
        homeScreen();
        System.out.println("Thanks for visiting The Burrito Place. Everything is fine.");
    }

    // Keeps running until the user picks 0.
    private void homeScreen() {
        while (true) {
            System.out.println();
            System.out.println("========================================");
            System.out.println("           THE BURRITO PLACE");
            System.out.println("========================================");
            System.out.println("1) New Order");
            System.out.println("0) Exit");

            int choice = readInt("Choose an option: ", 0, 1);
            if (choice == 0) {
                return;
            }

            currentOrder = new Order();
            orderScreen();
        }
    }

    // Loops until the order is checked out or canceled, then goes back home.
    private void orderScreen() {
        while (true) {
            System.out.println();
            System.out.println("----------- YOUR ORDER -----------");
            System.out.printf("Items: %d   Total so far: $%.2f%n",
                    currentOrder.getItems().size(), currentOrder.getTotal());
            System.out.println("1) Add Burrito");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Main Side");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");

            int choice = readInt("Choose an option: ", 0, 4);
            switch (choice) {
                case 1 -> addItemScreen();
                case 2 -> addDrinkScreen();
                case 3 -> addSideScreen();
                case 4 -> {
                    if (checkoutScreen()) {
                        return; // order finished (confirmed or canceled)
                    }
                }
                case 0 -> {
                    System.out.println("Order canceled.");
                    currentOrder = null;
                    return;
                }
            }
        }
    }

    // ========================================================
    // PART 2: add burrito (coming next)
    // ========================================================

    private void addItemScreen() {
        System.out.println("(Add Burrito - coming in part 2)");
    }

    // ========================================================
    // PART 3: drinks and sides (coming soon)
    // ========================================================

    private void addDrinkScreen() {
        System.out.println("(Add Drink - coming in part 3)");
    }

    private void addSideScreen() {
        System.out.println("(Add Side - coming in part 3)");
    }

    // ========================================================
    // PART 4: checkout (coming soon)
    // Returns true when the order is done and we should go back home.
    // ========================================================

    private boolean checkoutScreen() {
        System.out.println("(Checkout - coming in part 4)");
        return false;
    }

    // ========================================================
    // INPUT HELPERS: used by every screen
    // ========================================================

    // Asks until the user types a whole number between min and max.
    private int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int number = Integer.parseInt(input);
                if (number >= min && number <= max) {
                    return number;
                }
            } catch (NumberFormatException e) {
                // not a number, fall through to the message below
            }
            System.out.printf("Please enter a number from %d to %d.%n", min, max);
        }
    }

    // Asks a yes/no question. Returns true for y/yes.
    private boolean readYesNo(String prompt) {
        while (true) {
            System.out.print(prompt + " (y/n): ");
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("y") || input.equals("yes")) {
                return true;
            }
            if (input.equals("n") || input.equals("no")) {
                return false;
            }
            System.out.println("Please type y or n.");
        }
    }

    // Prints a numbered list and returns the item the user picked.
    // Example: chooseFromList("Pick a drink", Menu.getDrinkFlavors())
    private <T> T chooseFromList(String title, List<T> options) {
        System.out.println(title + ":");
        for (int i = 0; i < options.size(); i++) {
            System.out.printf("  %d) %s%n", i + 1, options.get(i));
        }
        int choice = readInt("Choose: ", 1, options.size());
        return options.get(choice - 1);
    }
}
