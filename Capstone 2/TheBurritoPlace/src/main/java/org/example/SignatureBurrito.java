package org.example;

// A ready-made burrito from the menu. It starts as a Regular with preset toppings,
// and the customer can still customize it (add/remove toppings, Dorado).
public class SignatureBurrito extends Burrito {
    private final String name;

    public SignatureBurrito(String name, String tortillaType) {
        super(Size.MEDIUM, tortillaType); // signature burritos are Regular size
        this.name = name;
    }

    public String getName() {
        return name;
    }

    // Birria, Oaxaca, Mexican rice, grilled onions, cilantro, consome, dorado
    public static SignatureBurrito buildBirriaSpecial() {
        SignatureBurrito burrito = new SignatureBurrito("Birria Especial", "Flour");
        burrito.addFromMenu("Birria");
        burrito.addFromMenu("Oaxaca");
        burrito.addFromMenu("Mexican Rice");
        burrito.addFromMenu("Grilled Onions");
        burrito.addFromMenu("Cilantro");
        burrito.addFromMenu("Birria Consome");
        burrito.setDorado(true);
        return burrito;
    }

    // Al pastor, pineapple pico, rice, pinto beans, Salsa Verde
    public static SignatureBurrito buildAlPastorClasico() {
        SignatureBurrito burrito = new SignatureBurrito("Al Pastor Clasico", "Flour");
        burrito.addFromMenu("Al Pastor");
        burrito.addFromMenu("Pineapple Pico");
        burrito.addFromMenu("Mexican Rice");
        burrito.addFromMenu("Pinto Beans");
        burrito.addFromMenu("Salsa Verde");
        return burrito;
    }

    // Chorizo, Cotija, black beans, roasted corn, chipotle crema
    public static SignatureBurrito buildChorizoLoco() {
        SignatureBurrito burrito = new SignatureBurrito("Chorizo Loco", "Flour");
        burrito.addFromMenu("Chorizo");
        burrito.addFromMenu("Cotija");
        burrito.addFromMenu("Black Beans");
        burrito.addFromMenu("Roasted Corn");
        burrito.addFromMenu("Chipotle Crema");
        return burrito;
    }

    // Looks the topping up on the Menu and adds it (not extra).
    // Throws an error right away if a name is misspelled, so typos are easy to find.
    private void addFromMenu(String toppingName) {
        Topping topping = Menu.findTopping(toppingName);
        if (topping == null) {
            throw new IllegalArgumentException("Topping not on menu: " + toppingName);
        }
        addTopping(topping, false);
    }

    // Example: Birria Especial - Regular Burrito (Flour, Dorado) - $14.00
    @Override
    public String getDescription() {
        return name + " - " + super.getDescription();
    }
}
