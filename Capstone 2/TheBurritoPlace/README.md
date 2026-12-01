<div align="center">

# 🌯 The Burrito Place

### Point of Sale (POS) Application — Capstone 2

*Welcome! Everything is fine.*

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![Console App](https://img.shields.io/badge/Console-App-2ea44f?style=for-the-badge&logo=windowsterminal&logoColor=white)
![OOP](https://img.shields.io/badge/OOP-Inheritance%20%7C%20Polymorphism-blueviolet?style=for-the-badge)

**Author:** Pablo Rangel &nbsp;•&nbsp; **Version:** Capstone 2 — Custom Food Shop, Version 7.2 Y (solo)

</div>

---

## 📖 Table of Contents

- [About the Project](#-about-the-project)
- [Features](#-features)
- [Menu & Prices](#-menu--prices)
- [How to Run](#️-how-to-run)
- [How to Use](#-how-to-use)
- [Sample Receipt](#-sample-receipt)
- [Project Design](#️-project-design)
- [OOP Concepts Used](#-oop-concepts-used)
- [Project Structure](#-project-structure)
- [Screenshots](#-screenshots)
- [Future Improvements](#-future-improvements)
- [Acknowledgements](#-acknowledgements)

---

## 🌮 About the Project

**The Burrito Place** is a console-based point of sale application for a Mexican-style burrito shop. It replaces taking orders on paper by letting a customer **build a custom order step by step**, review it, and check out. When an order is confirmed, a **receipt is saved to a file**.

Customers can build their own burrito with **birria, al pastor, asada, chorizo, carnitas or pollo asado**, customize it with toppings, sauces and the crispy **"Dorado"** option, or start from one of three **signature burritos**. They can also add drinks and sides.

> 💡 The project is built with **Object Oriented Analysis and Design**: interfaces, inheritance, enums, encapsulation and polymorphism.

<div align="center">
  <img src="src/main/resources/image.png" alt="The Burrito Place menu" width="600">
</div>

---

## ✨ Features

| | Feature |
|---|---|
| 🏠 | Home screen that keeps running until the user chooses to exit |
| 🧾 | Order screen: add burrito, add drink, add main side, checkout, cancel |
| 📏 | Burritos in 3 sizes: **Mini**, **Regular**, **Grande** |
| 🫓 | Tortillas: Flour, Whole Wheat, Spinach, Jalapeño-Cheddar |
| 🥩 | Premium meats with an **extra meat** option |
| 🧀 | Premium toppings (cheeses and guacamole) with an **extra** option |
| 🥗 | 12 regular toppings, included (extras are free) |
| 🌶️ | 6 sauces included, including **Birria Consomé** |
| 🔥 | Special option: **"Make it Dorado"** (griddled crispy) |
| ⭐ | **Signature burritos** you can customize: add/remove toppings, toggle Dorado |
| 💲 | Topping prices are shown for the burrito's size while you pick |
| 🥤 | Drinks in 3 sizes (Small, Medium, Large) and main sides |
| ✅ | An order with 0 burritos must include at least one drink or side (empty orders can't check out) |
| 💵 | Checkout shows every item, all toppings and the total cost |
| 💾 | Confirm saves a receipt file — Cancel deletes the order |
| 🛡️ | Input validation: letters or out-of-range numbers ask again instead of crashing |

Receipts are saved in the `receipts/` folder, named by date and time:

```
receipts/20261201-180733.txt   ← yyyyMMdd-HHmmss.txt
```

---

## 💲 Menu & Prices

### 🌯 Burritos

Tortillas: Flour, Whole Wheat, Spinach, Jalapeño-Cheddar

| Item | Mini | Regular | Grande |
|---|:---:|:---:|:---:|
| **Burrito** (any tortilla) | $8.00 | $10.50 | $13.00 |
| **Meat** (premium) | $1.00 | $2.00 | $3.00 |
| ↳ Extra meat | $0.50 | $1.00 | $1.50 |
| **Premium topping** | $0.75 | $1.50 | $2.25 |
| ↳ Extra premium | $0.30 | $0.60 | $0.90 |
| Regular toppings | Included | Included | Included |
| Sauces | Included | Included | Included |
| Dorado option 🔥 | Included | Included | Included |

> "Extra" is charged **on top of** the normal price. Example: extra Birria on a Regular = $2.00 + $1.00 = **$3.00**.

### 🥩 Toppings

| Type | Items |
|---|---|
| **Meats** (premium) | Birria, Al Pastor, Asada, Chorizo, Carnitas, Pollo Asado |
| **Premium toppings** | Oaxaca, Cotija, Queso Fresco, Guacamole |
| **Regular toppings** (included) | Mexican Rice, Cilantro-Lime Rice, Black Beans, Pinto Beans, Pico de Gallo, Pineapple Pico, Peppers & Onions, Grilled Onions, Cilantro, Lettuce, Roasted Corn, Pickled Jalapeños |
| **Sauces** (included) | Salsa Roja, Salsa Verde, Chipotle Crema, Habanero Salsa, Crema Mexicana, Birria Consomé |

### ⭐ Signature Burritos

Regular size, Flour tortilla — customize any of them.

| Burrito | Toppings | Price |
|---|---|:---:|
| **Birria Especial** | Birria, Oaxaca, Mexican rice, grilled onions, cilantro, consomé, Dorado | $14.00 |
| **Al Pastor Clásico** | Al pastor, pineapple pico, Mexican rice, pinto beans, Salsa Verde | $12.50 |
| **Chorizo Loco** | Chorizo, Cotija, black beans, roasted corn, chipotle crema | $14.00 |

### 🥤 Drinks & Sides

| Item | Small | Medium | Large |
|---|:---:|:---:|:---:|
| **Drinks** — Horchata, Jamaica, Tamarindo, Mexican Coke, Jarritos, Agua Fresca | $2.00 | $2.50 | $3.00 |
| **Main sides** — Chips & Salsa, Chips & Guac, Elote Cup, Churro Bites | $1.50 | — | — |

---

## ▶️ How to Run

**Requirements:** Java 17+ (Maven optional)

**IntelliJ IDEA (easiest):** open the `TheBurritoPlace` folder and run `Main.java`.

**Command line with Maven:**

```bash
# 1. Clone the repo
git clone https://github.com/pablorangeeel/BootCamp_Rangel.git

# 2. Go into the project
cd "BootCamp_Rangel/Capstone 2/TheBurritoPlace"

# 3. Build and run
mvn compile
mvn exec:java -Dexec.mainClass="org.example.Main"
```

Receipts are written to a `receipts/` folder in the directory you run the program from.

---

## 🧭 How to Use

```
┌──────────────────────────┐
│       HOME SCREEN        │
│  1) New Order            │
│  0) Exit                 │
└────────────┬─────────────┘
             ▼
┌──────────────────────────┐
│       ORDER SCREEN       │   shows item count + running total
│  1) Add Burrito          │
│  2) Add Drink            │
│  3) Add Main Side        │
│  4) Checkout             │
│  0) Cancel Order         │
└────────────┬─────────────┘
             ▼
┌──────────────────────────┐
│         CHECKOUT         │
│  1) Confirm → receipt    │
│  2) Keep Ordering        │
│  0) Cancel → delete      │
└──────────────────────────┘
```

### Add Burrito

**1) Build Your Own** walks you through:

1. Tortilla
2. Size (Mini / Regular / Grande)
3. Meats — pick as many as you want, choose *extra* for each
4. Premium toppings — same as meats
5. Regular toppings
6. Sauces
7. Make it Dorado? 🔥

**2) Signature Burrito** — pick Birria Especial, Al Pastor Clásico or Chorizo Loco, then customize:

- Add a topping
- Remove a topping
- Make it Dorado / Remove Dorado

Either way, you see the finished burrito with its price and confirm before it's added to the order.

### Add Drink / Add Main Side

Pick a flavor and size for drinks, or pick a side. They go straight onto the order.

---

## 🧾 Sample Receipt

`receipts/20261201-180733.txt`

```
========================================
           THE BURRITO PLACE
========================================
Order time: 12/01/2026 06:07 PM
----------------------------------------
Regular Burrito (Flour, Dorado) - $14.60
   - Birria
   - Extra Oaxaca
   - Salsa Verde
Chorizo Loco - Regular Burrito (Flour, Dorado) - $14.00
   - Chorizo
   - Cotija
   - Black Beans
   - Roasted Corn
   - Chipotle Crema
Large Horchata - $3.00
Chips & Guac - $1.50
----------------------------------------
TOTAL: $33.10

Please enjoy your burrito. Everything is fine.
```

---

## 🏗️ Project Design

<div align="center">
  <img src="src/main/resources/mermaid-diagram-2026-12-01-104255.png" alt="Class diagram" width="700">
</div>

| Class | Type | Role |
|---|---|---|
| `Main` | class | Starts the app: `new UserInterface().start()` |
| `UserInterface` | class | All screens and user input. Only asks and prints — no prices or rules here |
| `Priceable` | interface | `getPrice()` and `getDescription()` — implemented by `Burrito`, `Drink`, `Side` |
| `Order` | class | Holds a `List<Priceable>` and the order time; totals the order, checks the rules, builds the details text |
| `Burrito` | class | Size, tortilla, list of `ToppingChoice`, Dorado flag; price = size base price + toppings |
| `SignatureBurrito` | class | Extends `Burrito` with a name and preset toppings (`buildBirriaSpecial()`, `buildAlPastorClasico()`, `buildChorizoLoco()`) |
| `ToppingChoice` | class | A `Topping` the customer picked + whether it's extra |
| `Topping` | class | Name + `ToppingType`; `getPrice(Size, extra)` switches on the type |
| `ToppingType` | enum | `MEAT`, `PREMIUM`, `REGULAR`, `SAUCE` |
| `Size` | enum | `SMALL`, `MEDIUM`, `LARGE` — holds burrito/drink names and base prices |
| `Drink` | class | Size + flavor |
| `Side` | class | Name, flat $1.50 |
| `Menu` | class | All tortillas, toppings, drinks and sides; `getToppingsByType()` and `findTopping()` |
| `ReceiptWriter` | class | Saves the order to `receipts/yyyyMMdd-HHmmss.txt`; returns `true` if it worked |

### Design decisions

- **One `Topping` class + a `ToppingType` enum** instead of four subclasses — the toppings only differ by price, so a `switch` on the type is simpler than a class for each.
- **`Size` stores two sets of names** — burritos say Mini / Regular / Grande, drinks say Small / Medium / Large, but it's the same three sizes.
- **`ToppingChoice` holds the "extra" flag** — the same Birria can be extra on one burrito and normal on another, so "extra" belongs to the choice, not the menu item.
- **`UserInterface` has no business logic** — prices, rules and saving live in the model classes, so a web front end can reuse them unchanged.

---

## 🧠 OOP Concepts Used

| Concept | Where |
|---|---|
| **Interface** | `Priceable` — `Burrito`, `Drink` and `Side` all implement it |
| **Polymorphism** | `Order.getTotal()` calls `item.getPrice()` on every `Priceable` without knowing its type |
| **Inheritance** | `SignatureBurrito extends Burrito` |
| **Method overriding** | `SignatureBurrito.getDescription()` adds the burrito's name in front of `super.getDescription()` |
| **Encapsulation** | All fields are `private`; access goes through getters and methods like `addTopping()` |
| **Enums** | `Size` (with fields and getters) and `ToppingType` |
| **Composition** | `Order` has `Priceable` items; `Burrito` has `ToppingChoice`s |
| **Exception handling** | `ReceiptWriter` (try-with-resources for files), `UserInterface.readInt()` (bad number input) |

---

## 📁 Project Structure

```
TheBurritoPlace/
├── pom.xml
├── README.md
├── receipts/                         ← saved receipt files (created on first order)
└── src/main/
    ├── java/org/example/
    │   ├── Main.java
    │   ├── UserInterface.java
    │   ├── Menu.java
    │   ├── Order.java
    │   ├── ReceiptWriter.java
    │   ├── Priceable.java
    │   ├── Burrito.java
    │   ├── SignatureBurrito.java
    │   ├── ToppingChoice.java
    │   ├── Topping.java
    │   ├── ToppingType.java
    │   ├── Size.java
    │   ├── Drink.java
    │   └── Side.java
    └── resources/
        ├── image.png                             ← menu
        └── mermaid-diagram-2026-12-01-104255.png ← class diagram
```

---

## 📸 Screenshots

> 🚧 *Coming soon:* home screen, order screen, building a burrito, checkout and a receipt file.

<!-- Add your screenshots like this:
![Home Screen](src/main/resources/screenshots/home.png)
-->

---

## 🚀 Future Improvements

- [ ] 🌐 Web front end (HTML/CSS/JavaScript) talking to a Java web server that reuses the same model classes
- [ ] 🫓 Choose the tortilla for signature burritos
- [ ] 🌯 More signature burritos and a combo meal option
- [ ] 📊 Saving order history and daily sales totals
- [ ] 🧪 Unit tests for pricing (`Topping`, `Burrito`, `Order`)

---

## 🙏 Acknowledgements

Built as **Capstone 2** for **[Your Program]**. Thanks to my instructor for approving the Version 7.2 Y project.

<div align="center">

---

*Please enjoy your burrito. Everything is fine.*

Made with ❤️ and 🌯 by **Pablo Rangel**

</div>
