package org.example;

// One topping on the menu, like "Birria" (MEAT) or "Salsa Verde" (SAUCE).
public class Topping {
    private final String name;
    private final ToppingType type;

    public Topping(String name, ToppingType type) {
        this.name = name;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public ToppingType getType() {
        return type;
    }

    // Price of this topping on a burrito of the given size.
    // If extra is true, the extra charge is added on top of the normal price.
    public double getPrice(Size size, boolean extra) {
        double price = 0.00;
        double extraPrice = 0.00;

        switch (type) {
            case MEAT -> {
                price = pickBySize(size, 1.00, 2.00, 3.00);
                extraPrice = pickBySize(size, 0.50, 1.00, 1.50);
            }
            case PREMIUM -> {
                price = pickBySize(size, 0.75, 1.50, 2.25);
                extraPrice = pickBySize(size, 0.30, 0.60, 0.90);
            }
            case REGULAR, SAUCE -> {
                // included, extras are free
            }
        }

        if (extra) {
            return price + extraPrice;
        }
        return price;
    }

    // Returns the small, medium or large value depending on the size.
    private double pickBySize(Size size, double small, double medium, double large) {
        return switch (size) {
            case SMALL -> small;
            case MEDIUM -> medium;
            case LARGE -> large;
        };
    }

    @Override
    public String toString() {
        return name;
    }
}
