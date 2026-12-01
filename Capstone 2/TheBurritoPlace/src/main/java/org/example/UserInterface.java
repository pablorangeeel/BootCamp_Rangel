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
    // PART 2: add burrito
    // ========================================================

    // Lets the customer build their own burrito or start from a signature one.
    private void addItemScreen() {
        System.out.println();
        System.out.println("----------- ADD BURRITO -----------");
        System.out.println("1) Build Your Own");
        System.out.println("2) Signature Burrito");
        System.out.println("0) Back");

        int choice = readInt("Choose an option: ", 0, 2);
        Burrito burrito;
        if (choice == 1) {
            burrito = buildYourOwn();
        } else if (choice == 2) {
            burrito = chooseSignature();
        } else {
            return;
        }

        // Show the finished burrito and let them confirm before it goes on the order.
        System.out.println();
        System.out.println(burrito.getDescription());
        if (readYesNo("Add this burrito to your order?")) {
            currentOrder.addItem(burrito);
            System.out.println("Burrito added!");
        } else {
            System.out.println("Burrito discarded.");
        }
    }

    // Walks through every step: tortilla, size, meats, premium, regular, sauces, Dorado.
    private Burrito buildYourOwn() {
        String tortilla = chooseFromList("Choose your tortilla", Menu.getTortillaTypes());
        Size size = chooseSize();

        Burrito burrito = new Burrito(size, tortilla);
        pickToppings(burrito, ToppingType.MEAT, "Meats (premium)", true);
        pickToppings(burrito, ToppingType.PREMIUM, "Premium toppings", true);
        pickToppings(burrito, ToppingType.REGULAR, "Regular toppings (included)", true);
        pickToppings(burrito, ToppingType.SAUCE, "Sauces (included)", false);

        burrito.setDorado(readYesNo("Make it Dorado (griddled crispy)?"));
        return burrito;
    }

    // Shows Mini / Regular / Grande with their prices and returns the Size picked.
    private Size chooseSize() {
        Size[] sizes = Size.values(); // SMALL, MEDIUM, LARGE
        System.out.println("Choose your size:");
        for (int i = 0; i < sizes.length; i++) {
            System.out.printf("  %d) %s - $%.2f%n",
                    i + 1, sizes[i].getBurritoName(), sizes[i].getBurritoPrice());
        }
        int choice = readInt("Choose: ", 1, sizes.length);
        return sizes[choice - 1];
    }

    // Lets the customer add as many toppings of one type as they want. 0 = done.
    // Prices shown match the burrito's size, so the customer sees what they'll pay.
    private void pickToppings(Burrito burrito, ToppingType type, String title, boolean askExtra) {
        List<Topping> options = Menu.getToppingsByType(type);

        while (true) {
            System.out.println();
            System.out.println(title + ":");
            for (int i = 0; i < options.size(); i++) {
                Topping topping = options.get(i);
                double price = topping.getPrice(burrito.getSize(), false);
                if (price > 0) {
                    System.out.printf("  %d) %s (+$%.2f)%n", i + 1, topping.getName(), price);
                } else {
                    System.out.printf("  %d) %s%n", i + 1, topping.getName());
                }
            }
            System.out.println("  0) Done");

            int choice = readInt("Add a topping: ", 0, options.size());
            if (choice == 0) {
                return;
            }

            Topping picked = options.get(choice - 1);
            boolean extra = askExtra && readYesNo("Extra " + picked.getName() + "?");
            burrito.addTopping(picked, extra);
            System.out.println("Added " + (extra ? "extra " : "") + picked.getName() + ".");
        }
    }

    // Picks one of the three signature burritos, then lets the customer customize it.
    private Burrito chooseSignature() {
        System.out.println();
        System.out.println("Signature Burritos (Regular size):");
        System.out.println("1) Birria Especial");
        System.out.println("2) Al Pastor Clasico");
        System.out.println("3) Chorizo Loco");

        int choice = readInt("Choose: ", 1, 3);
        SignatureBurrito burrito = switch (choice) {
            case 1 -> SignatureBurrito.buildBirriaSpecial();
            case 2 -> SignatureBurrito.buildAlPastorClasico();
            default -> SignatureBurrito.buildChorizoLoco();
        };

        customizeScreen(burrito);
        return burrito;
    }

    // Add/remove toppings or flip Dorado until the customer is happy.
    private void customizeScreen(Burrito burrito) {
        while (true) {
            System.out.println();
            System.out.println(burrito.getDescription());
            System.out.println("1) Add a topping");
            System.out.println("2) Remove a topping");
            System.out.println("3) " + (burrito.isDorado() ? "Remove Dorado" : "Make it Dorado"));
            System.out.println("0) Done customizing");

            int choice = readInt("Choose an option: ", 0, 3);
            switch (choice) {
                case 1 -> {
                    ToppingType type = chooseFromList("Which kind of topping",
                            List.of(ToppingType.values()));
                    pickToppings(burrito, type, type + " toppings", type != ToppingType.SAUCE);
                }
                case 2 -> {
                    if (burrito.getToppings().isEmpty()) {
                        System.out.println("There are no toppings to remove.");
                    } else {
                        ToppingChoice toRemove = chooseFromList("Remove which topping",
                                burrito.getToppings());
                        burrito.removeTopping(toRemove.getTopping().getName());
                        System.out.println("Removed " + toRemove.getTopping().getName() + ".");
                    }
                }
                case 3 -> burrito.setDorado(!burrito.isDorado());
                case 0 -> {
                    return;
                }
            }
        }
    }

    // ========================================================
    // PART 3: drinks and sides
    // ========================================================

    // Flavor, then size, then it goes on the order.
    private void addDrinkScreen() {
        System.out.println();
        System.out.println("----------- ADD DRINK -----------");
        String flavor = chooseFromList("Choose a flavor", Menu.getDrinkFlavors());
        Size size = chooseDrinkSize();

        Drink drink = new Drink(size, flavor);
        currentOrder.addItem(drink);
        System.out.println("Added: " + drink.getDescription());
    }

    // Same idea as chooseSize(), but shows Small / Medium / Large and drink prices.
    private Size chooseDrinkSize() {
        Size[] sizes = Size.values();
        System.out.println("Choose your size:");
        for (int i = 0; i < sizes.length; i++) {
            System.out.printf("  %d) %s - $%.2f%n",
                    i + 1, sizes[i].getDrinkName(), sizes[i].getDrinkPrice());
        }
        int choice = readInt("Choose: ", 1, sizes.length);
        return sizes[choice - 1];
    }

    // Every side is $1.50, so it's just one pick.
    private void addSideScreen() {
        System.out.println();
        System.out.println("----------- ADD MAIN SIDE -----------");
        String name = chooseFromList("Main sides ($1.50 each)", Menu.getSides());

        Side side = new Side(name);
        currentOrder.addItem(side);
        System.out.println("Added: " + side.getDescription());
    }

    // ========================================================
    // PART 4: checkout
    // Returns true when the order is done and we should go back home.
    // Returns false to go back to the order screen and keep adding items.
    // ========================================================

    private boolean checkoutScreen() {
        // Rule check first: an empty order can't be checked out.
        if (!currentOrder.isValid()) {
            System.out.println();
            System.out.println("Your order is empty. Add a burrito, drink or side first.");
            return false;
        }

        System.out.println();
        System.out.println("=============== CHECKOUT ===============");
        System.out.println(currentOrder.getDetails());
        System.out.println("========================================");
        System.out.println("1) Confirm");
        System.out.println("2) Keep Ordering");
        System.out.println("0) Cancel Order");

        int choice = readInt("Choose an option: ", 0, 2);
        switch (choice) {
            case 1 -> {
                if (receiptWriter.save(currentOrder)) {
                    System.out.println("Order confirmed! Your receipt was saved.");
                } else {
                    System.out.println("Order confirmed, but the receipt could not be saved.");
                }
                currentOrder = null;
                return true;
            }
            case 0 -> {
                System.out.println("Order canceled.");
                currentOrder = null;
                return true;
            }
            default -> {
                return false; // 2: back to the order screen
            }
        }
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
