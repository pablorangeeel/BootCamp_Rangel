package org.example;

import java.util.List;
import java.util.Scanner;

import static org.example.ConsoleStyle.*;

// The console screens. This class only asks questions and prints things;
// all the real work (prices, rules, saving) lives in the other classes.
// Colors and layout helpers come from ConsoleStyle.
public class UserInterface {
    private final Scanner scanner = new Scanner(System.in);
    private final ReceiptWriter receiptWriter = new ReceiptWriter();
    private Order currentOrder;

    // ========================================================
    // PART 1: start, home screen, order screen
    // ========================================================

    public void start() {
        homeScreen();
        System.out.println();
        System.out.println(MAGENTA + BOLD + "  Thanks for visiting The Burrito Place. Everything is fine." + RESET);
        System.out.println();
    }

    // Keeps running until the user picks 0.
    private void homeScreen() {
        while (true) {
            System.out.println();
            title("THE BURRITO PLACE");
            System.out.println(DIM + "        Handmade burritos, made your way" + RESET);
            System.out.println();
            option(1, "New Order");
            option(0, "Exit");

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
            section("YOUR ORDER");
            System.out.println("  Items: " + BOLD + currentOrder.getItems().size() + RESET
                    + "    Total so far: " + GREEN + BOLD + money(currentOrder.getTotal()) + RESET);
            System.out.println();
            option(1, "Add Burrito");
            option(2, "Add Drink");
            option(3, "Add Main Side");
            option(4, "Checkout");
            option(0, "Cancel Order");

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
                    warning("Order canceled.");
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
        section("ADD BURRITO");
        option(1, "Build Your Own");
        option(2, "Signature Burrito");
        option(0, "Back");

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
        section("YOUR BURRITO");
        highlight(burrito.getDescription());
        System.out.println();
        if (readYesNo("Add this burrito to your order?")) {
            currentOrder.addItem(burrito);
            success("Burrito added!");
        } else {
            warning("Burrito discarded.");
        }
    }

    // Walks through every step: tortilla, size, meats, premium, regular, sauces, Dorado.
    private Burrito buildYourOwn() {
        section("BUILD YOUR OWN");
        String tortilla = chooseFromList("Choose your tortilla", Menu.getTortillaTypes());
        Size size = chooseSize();

        Burrito burrito = new Burrito(size, tortilla);
        pickToppings(burrito, ToppingType.MEAT, "Meats (premium)", true);
        pickToppings(burrito, ToppingType.PREMIUM, "Premium toppings", true);
        pickToppings(burrito, ToppingType.REGULAR, "Regular toppings (included)", true);
        pickToppings(burrito, ToppingType.SAUCE, "Sauces (included)", false);

        System.out.println();
        burrito.setDorado(readYesNo("Make it Dorado (griddled crispy)?"));
        return burrito;
    }

    // Shows Mini / Regular / Grande with their prices and returns the Size picked.
    private Size chooseSize() {
        Size[] sizes = Size.values(); // SMALL, MEDIUM, LARGE
        System.out.println();
        System.out.println(BOLD + "Choose your size:" + RESET);
        for (int i = 0; i < sizes.length; i++) {
            option(i + 1, sizes[i].getBurritoName(), money(sizes[i].getBurritoPrice()));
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
            System.out.println(BOLD + title + ":" + RESET);
            for (int i = 0; i < options.size(); i++) {
                Topping topping = options.get(i);
                double price = topping.getPrice(burrito.getSize(), false);
                if (price > 0) {
                    option(i + 1, topping.getName(), "+" + money(price));
                } else {
                    option(i + 1, topping.getName());
                }
            }
            option(0, DIM + "Done" + RESET);

            int choice = readInt("Add a topping: ", 0, options.size());
            if (choice == 0) {
                return;
            }

            Topping picked = options.get(choice - 1);
            boolean extra = askExtra && readYesNo("Extra " + picked.getName() + "?");
            burrito.addTopping(picked, extra);
            success("Added " + (extra ? "extra " : "") + picked.getName() + ".");
        }
    }

    // Picks one of the three signature burritos, then lets the customer customize it.
    private Burrito chooseSignature() {
        section("SIGNATURE BURRITOS");
        System.out.println(DIM + "  All signature burritos come in Regular size." + RESET);
        option(1, "Birria Especial");
        option(2, "Al Pastor Clasico");
        option(3, "Chorizo Loco");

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
            section("CUSTOMIZE");
            highlight(burrito.getDescription());
            System.out.println();
            option(1, "Add a topping");
            option(2, "Remove a topping");
            option(3, burrito.isDorado() ? "Remove Dorado" : "Make it Dorado");
            option(0, "Done customizing");

            int choice = readInt("Choose an option: ", 0, 3);
            switch (choice) {
                case 1 -> {
                    ToppingType type = chooseFromList("Which kind of topping",
                            List.of(ToppingType.values()));
                    pickToppings(burrito, type, type + " toppings", type != ToppingType.SAUCE);
                }
                case 2 -> {
                    if (burrito.getToppings().isEmpty()) {
                        warning("There are no toppings to remove.");
                    } else {
                        ToppingChoice toRemove = chooseFromList("Remove which topping",
                                burrito.getToppings());
                        burrito.removeTopping(toRemove.getTopping().getName());
                        success("Removed " + toRemove.getTopping().getName() + ".");
                    }
                }
                case 3 -> {
                    burrito.setDorado(!burrito.isDorado());
                    success(burrito.isDorado() ? "Made it Dorado." : "Dorado removed.");
                }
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
        section("ADD DRINK");
        String flavor = chooseFromList("Choose a flavor", Menu.getDrinkFlavors());
        Size size = chooseDrinkSize();

        Drink drink = new Drink(size, flavor);
        currentOrder.addItem(drink);
        success("Added: " + drink.getDescription());
    }

    // Same idea as chooseSize(), but shows Small / Medium / Large and drink prices.
    private Size chooseDrinkSize() {
        Size[] sizes = Size.values();
        System.out.println();
        System.out.println(BOLD + "Choose your size:" + RESET);
        for (int i = 0; i < sizes.length; i++) {
            option(i + 1, sizes[i].getDrinkName(), money(sizes[i].getDrinkPrice()));
        }
        int choice = readInt("Choose: ", 1, sizes.length);
        return sizes[choice - 1];
    }

    // Every side is $1.50, so it's just one pick.
    private void addSideScreen() {
        section("ADD MAIN SIDE");
        String name = chooseFromList("Main sides (" + GREEN + "$1.50" + RESET + BOLD + " each)",
                Menu.getSides());

        Side side = new Side(name);
        currentOrder.addItem(side);
        success("Added: " + side.getDescription());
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
            error("Your order is empty. Add a burrito, drink or side first.");
            return false;
        }

        System.out.println();
        title("CHECKOUT");
        printOrderDetails();
        divider();
        option(1, GREEN + "Confirm" + RESET);
        option(2, "Keep Ordering");
        option(0, RED + "Cancel Order" + RESET);

        int choice = readInt("Choose an option: ", 0, 2);
        switch (choice) {
            case 1 -> {
                System.out.println();
                loadingDots("Sending order to the kitchen", 8, 150);
                boolean saved = receiptWriter.save(currentOrder);
                if (saved) {
                    loadingDots("Printing receipt", 12, 200);
                }
                System.out.println();
                if (saved) {
                    success("Order confirmed! Your receipt was saved.");
                } else {
                    warning("Order confirmed, but the receipt could not be saved.");
                }
                currentOrder = null;
                return true;
            }
            case 0 -> {
                warning("Order canceled.");
                currentOrder = null;
                return true;
            }
            default -> {
                return false; // 2: back to the order screen
            }
        }
    }

    // Prints Order.getDetails() with color. The text itself stays plain
    // because the same text is written to the receipt file.
    private void printOrderDetails() {
        for (String line : currentOrder.getDetails().split("\n")) {
            if (line.startsWith("TOTAL")) {
                System.out.println(GREEN + BOLD + line + RESET);
            } else if (line.startsWith("----")) {
                divider();
            } else if (line.startsWith("Order time")) {
                System.out.println(DIM + line + RESET);
            } else {
                System.out.println(line);
            }
        }
    }

    // ========================================================
    // INPUT HELPERS: used by every screen
    // ========================================================

    // Asks until the user types a whole number between min and max.
    private int readInt(String text, int min, int max) {
        while (true) {
            prompt(text);
            String input = scanner.nextLine().trim();
            try {
                int number = Integer.parseInt(input);
                if (number >= min && number <= max) {
                    return number;
                }
            } catch (NumberFormatException e) {
                // not a number, fall through to the message below
            }
            error(String.format("Please enter a number from %d to %d.", min, max));
        }
    }

    // Asks a yes/no question. Returns true for y/yes.
    private boolean readYesNo(String text) {
        while (true) {
            prompt(text + " (y/n): ");
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("y") || input.equals("yes")) {
                return true;
            }
            if (input.equals("n") || input.equals("no")) {
                return false;
            }
            error("Please type y or n.");
        }
    }

    // Prints a numbered list and returns the item the user picked.
    // Example: chooseFromList("Pick a drink", Menu.getDrinkFlavors())
    private <T> T chooseFromList(String title, List<T> options) {
        System.out.println();
        System.out.println(BOLD + title + ":" + RESET);
        for (int i = 0; i < options.size(); i++) {
            option(i + 1, String.valueOf(options.get(i)));
        }
        int choice = readInt("Choose: ", 1, options.size());
        return options.get(choice - 1);
    }
}
