==================================================
THE BURRITO PLACE
Point of Sale (POS) Application - Capstone 2
==================================================

Author: Pablo Rangel
Version: Capstone 2 - Custom Food Shop, Version 7.2 Y (solo)


--------------------------------------------------
1. PROJECT DESCRIPTION
--------------------------------------------------
The Burrito Place is a console-based point of sale application for a
Mexican-style burrito shop. It replaces taking orders on paper by letting
a customer build a custom order step by step, review it, and check out.
When an order is confirmed, a receipt is saved to a file.

Customers can order burritos with birria, al pastor, asada, chorizo,
carnitas or pollo asado, and customize them with toppings, sauces and a
special crispy "Dorado" option. They can also add drinks and sides.

The project uses Object Oriented Analysis and Design (inheritance,
interfaces, abstraction and polymorphism).


--------------------------------------------------
2. MAIN FEATURES
--------------------------------------------------
- Home screen that keeps running until the user chooses to exit
- Order screen: add item, add drink, add main side, checkout, cancel
- Burritos in 3 sizes: Mini, Regular, Grande
- Choice of tortilla: Flour, Whole Wheat, Spinach, Jalapeno-Cheddar
- Premium toppings: meats (birria, al pastor, asada, chorizo, carnitas,
  pollo asado) and cheeses/guacamole, with extra options at extra cost
- Regular toppings (included): rice, beans, pico de gallo, and more
- 6 sauces/condiments (included), including Birria Consome
- Special option: "Make it Dorado" (griddled crispy)
- Drinks in 3 sizes (Small, Medium, Large) and main sides
- An order with 0 burritos must include at least one drink or side
- Checkout screen shows every item with all toppings and the total cost
- Confirm saves a receipt file; Cancel deletes the order
- Receipts are saved in the "receipts" folder, named by date and time
  (yyyyMMdd-HHmmss.txt, for example 20261130-121523.txt)
- (Bonus) Signature burritos that customers can customize:
  Birria Especial, Al Pastor Clasico, Chorizo Loco


--------------------------------------------------
3. MENU AND PRICES
--------------------------------------------------
Burritos (any tortilla)    Mini $8.00    Regular $10.50   Grande $13.00

Meats (premium)            Mini $1.00    Regular $2.00    Grande $3.00
  Extra meat               Mini $0.50    Regular $1.00    Grande $1.50

Premium toppings           Mini $0.75    Regular $1.50    Grande $2.25
(Oaxaca, Cotija, Queso Fresco, Guacamole)
  Extra cheese             Mini $0.30    Regular $0.60    Grande $0.90

Regular toppings: included (extras are free)
Sauces: included
Dorado option: included

Drinks                     Small $2.00   Medium $2.50     Large $3.00
Main sides                 $1.50


--------------------------------------------------
5. HOW TO USE
--------------------------------------------------
1) Home screen: choose 1 to start a new order or 0 to exit.
2) Order screen:
   1 - Add Item (build a burrito)
   2 - Add Drink
   3 - Add Main Side
   4 - Checkout
   0 - Cancel Order
3) Add Item walks you through: tortilla type, size, meats, premium
   toppings, regular toppings, sauces, extras, and the Dorado option.
4) Checkout shows the full order and total. Confirm to save the receipt,
   or Cancel to delete the order.


--------------------------------------------------
6. PROJECT DESIGN
--------------------------------------------------
Class diagram: docs/class-diagram.png

Main classes:
- Priceable (interface): implemented by Burrito, Drink and Side
- Burrito: size, tortilla, toppings, dorado option
- SignatureBurrito: extends Burrito with preset toppings
- Topping (abstract): MeatTopping, PremiumTopping, RegularTopping, Sauce
- Drink, Side
- Order: holds items, calculates total, checks the order rules
- ReceiptWriter: saves receipts to the receipts folder
- Menu: stores menu items and prices
- UserInterface: handles all screens and user input

Menu image: see docs/the-burrito-place-menu.png


--------------------------------------------------
7. PROJECT STRUCTURE
--------------------------------------------------
[Update this to match your actual folders]
  /src            source code
  /docs           class diagram and menu images
  /receipts       saved receipt files
  README.txt      this file


--------------------------------------------------
8. SCREENSHOTS
--------------------------------------------------
[Add screenshots of the home screen, order screen, checkout and a
receipt file here, plus your class diagram.]


--------------------------------------------------
9. FUTURE IMPROVEMENTS
--------------------------------------------------
- Online ordering
- More signature burritos and a combo meal option
- Saving order history and daily sales totals


--------------------------------------------------
10. ACKNOWLEDGEMENTS
--------------------------------------------------
Built as Capstone 2 for [Your Program]. Thanks to my instructor for
approving the Version 7.2 Y project.