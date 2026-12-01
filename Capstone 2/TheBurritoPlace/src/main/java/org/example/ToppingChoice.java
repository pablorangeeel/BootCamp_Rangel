package org.example;

// A topping the customer picked for their burrito, and whether they want extra of it.
// The same Topping (like "Birria") can be extra on one burrito and normal on another,
// so the extra flag lives here instead of on Topping.
public class ToppingChoice {
    private final Topping topping;
    private final boolean extra;

    public ToppingChoice(Topping topping, boolean extra) {
        this.topping = topping;
        this.extra = extra;
    }

    public Topping getTopping() {
        return topping;
    }

    public boolean isExtra() {
        return extra;
    }

    // Price of this choice on a burrito of the given size.
    public double getPrice(Size size) {
        return topping.getPrice(size, extra);
    }

    @Override
    public String toString() {
        if (extra) {
            return "Extra " + topping.getName();
        }
        return topping.getName();
    }
}
