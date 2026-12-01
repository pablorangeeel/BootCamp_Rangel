package org.example;

// A drink on the order, like a Large Horchata.
public class Drink implements Priceable {
    private final Size size;
    private final String flavor;

    public Drink(Size size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    public Size getSize() {
        return size;
    }

    public String getFlavor() {
        return flavor;
    }

    // Small $2.00, Medium $2.50, Large $3.00 (stored in the Size enum).
    @Override
    public double getPrice() {
        return size.getDrinkPrice();
    }

    // Example: Large Horchata - $3.00
    @Override
    public String getDescription() {
        return String.format("%s %s - $%.2f", size.getDrinkName(), flavor, getPrice());
    }
}
