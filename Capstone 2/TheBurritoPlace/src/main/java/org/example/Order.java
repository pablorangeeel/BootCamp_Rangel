package org.example;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

// One customer's order: every burrito, drink and side, plus when it was started.
public class Order {
    private final List<Priceable> items;
    private final LocalDateTime orderTime;

    public Order() {
        this.items = new ArrayList<>();
        this.orderTime = LocalDateTime.now();
    }

    public void addItem(Priceable item) {
        items.add(item);
    }

    public List<Priceable> getItems() {
        return items;
    }

    public LocalDateTime getOrderTime() {
        return orderTime;
    }

    // Adds up every item. Each item uses its own getPrice() (polymorphism).
    public double getTotal() {
        double total = 0;
        for (Priceable item : items) {
            total += item.getPrice();
        }
        return total;
    }

    // Rule: an order with 0 burritos must include at least one drink or side.
    public boolean isValid() {
        boolean hasBurrito = false;
        boolean hasDrinkOrSide = false;

        for (Priceable item : items) {
            if (item instanceof Burrito) {
                hasBurrito = true;
            } else if (item instanceof Drink || item instanceof Side) {
                hasDrinkOrSide = true;
            }
        }

        return hasBurrito || hasDrinkOrSide;
    }

    // Full order text for the checkout screen and the receipt.
    public String getDetails() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a");

        StringBuilder sb = new StringBuilder();
        sb.append("Order time: ").append(orderTime.format(formatter)).append("\n");
        sb.append("----------------------------------------\n");

        for (Priceable item : items) {
            sb.append(item.getDescription()).append("\n");
        }

        sb.append("----------------------------------------\n");
        sb.append(String.format("TOTAL: $%.2f", getTotal()));
        return sb.toString();
    }
}
