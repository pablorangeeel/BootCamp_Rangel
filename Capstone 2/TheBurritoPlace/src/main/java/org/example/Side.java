package org.example;

// A main side on the order, like Chips & Guac. Every side costs the same.
public class Side implements Priceable {
    private static final double PRICE = 1.50;

    private final String name;

    public Side(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public double getPrice() {
        return PRICE;
    }

    // Example: Chips & Guac - $1.50
    @Override
    public String getDescription() {
        return String.format("%s - $%.2f", name, getPrice());
    }
}
