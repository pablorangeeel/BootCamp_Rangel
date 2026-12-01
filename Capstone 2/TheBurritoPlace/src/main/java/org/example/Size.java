package org.example;

// The three sizes used by burritos and drinks.
// Burritos call them Mini / Regular / Grande, drinks call them Small / Medium / Large.
public enum Size {
    SMALL("Mini", "Small", 8.00, 2.00),
    MEDIUM("Regular", "Medium", 10.50, 2.50),
    LARGE("Grande", "Large", 13.00, 3.00);

    private final String burritoName;
    private final String drinkName;
    private final double burritoPrice;
    private final double drinkPrice;

    Size(String burritoName, String drinkName, double burritoPrice, double drinkPrice) {
        this.burritoName = burritoName;
        this.drinkName = drinkName;
        this.burritoPrice = burritoPrice;
        this.drinkPrice = drinkPrice;
    }

    public String getBurritoName() {
        return burritoName;
    }

    public String getDrinkName() {
        return drinkName;
    }

    public double getBurritoPrice() {
        return burritoPrice;
    }

    public double getDrinkPrice() {
        return drinkPrice;
    }
}
