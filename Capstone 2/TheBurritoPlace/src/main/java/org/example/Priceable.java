package org.example;

// Anything that can go on an order and has a price: Burrito, Drink, Side.
// Order keeps a List<Priceable>, so it can total any item without knowing its type.
public interface Priceable {

    double getPrice();

    String getDescription();
}
