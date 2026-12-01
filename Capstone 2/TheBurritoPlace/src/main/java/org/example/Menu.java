package org.example;

import java.util.ArrayList;
import java.util.List;

// Everything the shop sells. The screens read their options from here,
// and SignatureBurrito looks up its preset toppings here.
public class Menu {

    private static final List<String> TORTILLA_TYPES = List.of(
            "Flour", "Whole Wheat", "Spinach", "Jalapeno-Cheddar"
    );

    private static final List<Topping> TOPPINGS = List.of(
            // Meats (premium)
            new Topping("Birria", ToppingType.MEAT),
            new Topping("Al Pastor", ToppingType.MEAT),
            new Topping("Asada", ToppingType.MEAT),
            new Topping("Chorizo", ToppingType.MEAT),
            new Topping("Carnitas", ToppingType.MEAT),
            new Topping("Pollo Asado", ToppingType.MEAT),

            // Premium toppings
            new Topping("Oaxaca", ToppingType.PREMIUM),
            new Topping("Cotija", ToppingType.PREMIUM),
            new Topping("Queso Fresco", ToppingType.PREMIUM),
            new Topping("Guacamole", ToppingType.PREMIUM),

            // Regular toppings (included)
            new Topping("Mexican Rice", ToppingType.REGULAR),
            new Topping("Cilantro-Lime Rice", ToppingType.REGULAR),
            new Topping("Black Beans", ToppingType.REGULAR),
            new Topping("Pinto Beans", ToppingType.REGULAR),
            new Topping("Pico de Gallo", ToppingType.REGULAR),
            new Topping("Pineapple Pico", ToppingType.REGULAR),
            new Topping("Peppers & Onions", ToppingType.REGULAR),
            new Topping("Grilled Onions", ToppingType.REGULAR),
            new Topping("Cilantro", ToppingType.REGULAR),
            new Topping("Lettuce", ToppingType.REGULAR),
            new Topping("Roasted Corn", ToppingType.REGULAR),
            new Topping("Pickled Jalapenos", ToppingType.REGULAR),

            // Sauces (included)
            new Topping("Salsa Roja", ToppingType.SAUCE),
            new Topping("Salsa Verde", ToppingType.SAUCE),
            new Topping("Chipotle Crema", ToppingType.SAUCE),
            new Topping("Habanero Salsa", ToppingType.SAUCE),
            new Topping("Crema Mexicana", ToppingType.SAUCE),
            new Topping("Birria Consome", ToppingType.SAUCE)
    );

    private static final List<String> DRINK_FLAVORS = List.of(
            "Horchata", "Jamaica", "Tamarindo", "Mexican Coke", "Jarritos", "Agua Fresca"
    );

    private static final List<String> SIDES = List.of(
            "Chips & Salsa", "Chips & Guac", "Elote Cup", "Churro Bites"
    );

    public static List<String> getTortillaTypes() {
        return TORTILLA_TYPES;
    }

    public static List<Topping> getToppings() {
        return TOPPINGS;
    }

    // Example: getToppingsByType(ToppingType.SAUCE) gives only the sauces.
    public static List<Topping> getToppingsByType(ToppingType type) {
        List<Topping> result = new ArrayList<>();
        for (Topping topping : TOPPINGS) {
            if (topping.getType() == type) {
                result.add(topping);
            }
        }
        return result;
    }

    // Finds a topping by its name (ignores upper/lower case). Returns null if not found.
    public static Topping findTopping(String name) {
        for (Topping topping : TOPPINGS) {
            if (topping.getName().equalsIgnoreCase(name)) {
                return topping;
            }
        }
        return null;
    }

    public static List<String> getDrinkFlavors() {
        return DRINK_FLAVORS;
    }

    public static List<String> getSides() {
        return SIDES;
    }
}
