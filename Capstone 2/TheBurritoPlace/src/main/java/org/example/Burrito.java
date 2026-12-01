package org.example;

import java.util.ArrayList;
import java.util.List;

// A burrito the customer builds: size, tortilla, toppings and the Dorado option.
public class Burrito implements Priceable {
    private final Size size;
    private final String tortillaType;
    private final List<ToppingChoice> toppings;
    private boolean dorado;

    public Burrito(Size size, String tortillaType) {
        this.size = size;
        this.tortillaType = tortillaType;
        this.toppings = new ArrayList<>();
        this.dorado = false;
    }

    public void addTopping(Topping topping, boolean extra) {
        toppings.add(new ToppingChoice(topping, extra));
    }

    // Removes a topping by name (used when customizing a signature burrito).
    // Returns true if something was removed.
    public boolean removeTopping(String toppingName) {
        return toppings.removeIf(choice -> choice.getTopping().getName().equalsIgnoreCase(toppingName));
    }

    public Size getSize() {
        return size;
    }

    public String getTortillaType() {
        return tortillaType;
    }

    public List<ToppingChoice> getToppings() {
        return toppings;
    }

    public boolean isDorado() {
        return dorado;
    }

    public void setDorado(boolean dorado) {
        this.dorado = dorado;
    }

    // Base price for the size plus every topping. Dorado is included (free).
    @Override
    public double getPrice() {
        double total = size.getBurritoPrice();
        for (ToppingChoice choice : toppings) {
            total += choice.getPrice(size);
        }
        return total;
    }

    // Example:
    // Regular Burrito (Flour, Dorado) - $14.60
    //    - Birria
    //    - Extra Oaxaca
    @Override
    public String getDescription() {
        StringBuilder sb = new StringBuilder();
        sb.append(size.getBurritoName()).append(" Burrito (").append(tortillaType);
        if (dorado) {
            sb.append(", Dorado");
        }
        sb.append(String.format(") - $%.2f", getPrice()));

        for (ToppingChoice choice : toppings) {
            sb.append("\n   - ").append(choice);
        }
        return sb.toString();
    }
}
