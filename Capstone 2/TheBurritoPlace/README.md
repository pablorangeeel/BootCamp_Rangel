<div align="center">

# 🌯 The Burrito Place

### Point of Sale (POS) Application — Capstone 2

*Build your burrito, your way. No more paper orders.*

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
- [Project Design](#-project-design)
- [Project Structure](#-project-structure)
- [Screenshots](#-screenshots)
- [Future Improvements](#-future-improvements)
- [Acknowledgements](#-acknowledgements)

---

## 🌮 About the Project

**The Burrito Place** is a console-based point of sale application for a Mexican-style burrito shop. It replaces taking orders on paper by letting a customer **build a custom order step by step**, review it, and check out. When an order is confirmed, a **receipt is saved to a file**.

Customers can order burritos with **birria, al pastor, asada, chorizo, carnitas or pollo asado**, and customize them with toppings, sauces and a special crispy **"Dorado"** option. They can also add drinks and sides.

> 💡 The project is built with **Object Oriented Analysis and Design**: inheritance, interfaces, abstraction and polymorphism.

<div align="center">
  <img src="src/main/resources/the-burrito-place-menu.png" alt="The Burrito Place menu" width="600">
</div>

---

## ✨ Features

| | Feature |
|---|---|
| 🏠 | Home screen that keeps running until the user chooses to exit |
| 🧾 | Order screen: add item, add drink, add main side, checkout, cancel |
| 📏 | Burritos in 3 sizes: **Mini**, **Regular**, **Grande** |
| 🫓 | Tortillas: Flour, Whole Wheat, Spinach, Jalapeño-Cheddar |
| 🥩 | Premium meats: birria, al pastor, asada, chorizo, carnitas, pollo asado |
| 🧀 | Premium toppings: cheeses and guacamole, with "extra" options |
| 🥗 | Regular toppings included: rice, beans, pico de gallo, and more |
| 🌶️ | 6 sauces/condiments included, including **Birria Consomé** |
| 🔥 | Special option: **"Make it Dorado"** (griddled crispy) |
| 🥤 | Drinks in 3 sizes (Small, Medium, Large) and main sides |
| ✅ | An order with 0 burritos must include at least one drink or side |
| 💵 | Checkout shows every item, all toppings and the total cost |
| 💾 | Confirm saves a receipt file — Cancel deletes the order |
| ⭐ | **Bonus:** Signature burritos you can customize — *Birria Especial*, *Al Pastor Clásico*, *Chorizo Loco* |

Receipts are saved in the `receipts/` folder, named by date and time:

```
receipts/20261130-121523.txt   ← yyyyMMdd-HHmmss.txt
```

---

## 💲 Menu & Prices

### 🌯 Burritos

| Item | Mini | Regular | Grande |
|---|:---:|:---:|:---:|
| **Burrito** (any tortilla) | $8.00 | $10.50 | $13.00 |
| **Meat** (premium) | $1.00 | $2.00 | $3.00 |
| ↳ Extra meat | $0.50 | $1.00 | $1.50 |
| **Premium toppings** <br><sub>Oaxaca, Cotija, Queso Fresco, Guacamole</sub> | $0.75 | $1.50 | $2.25 |
| ↳ Extra cheese | $0.30 | $0.60 | $0.90 |
| Regular toppings | Included | Included | Included |
| Sauces | Included | Included | Included |
| Dorado option 🔥 | Included | Included | Included |

### 🥤 Drinks & Sides

| Item | Small | Medium | Large |
|---|:---:|:---:|:---:|
| **Drinks** | $2.00 | $2.50 | $3.00 |
| **Main sides** | $1.50 | — | — |

---

## ▶️ How to Run

**Requirements:** Java 17+ and Maven

```bash
# 1. Clone the repo
git clone https://github.com/pablorangeeel/BootCamp_Rangel.git

# 2. Go into the project
cd "BootCamp_Rangel/Capstone 2/TheBurritoPlace"

# 3. Build and run
mvn compile
mvn exec:java -Dexec.mainClass="org.example.Main"
```

> Or just open the project in IntelliJ IDEA and run `Main.java`.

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
│       ORDER SCREEN       │
│  1) Add Item (burrito)   │
│  2) Add Drink            │
│  3) Add Main Side        │
│  4) Checkout             │
│  0) Cancel Order         │
└────────────┬─────────────┘
             ▼
┌──────────────────────────┐
│         CHECKOUT         │
│  Confirm → save receipt  │
│  Cancel  → delete order  │
└──────────────────────────┘
```

**Add Item** walks you through building your burrito:

1. Tortilla type
2. Size
3. Meats
4. Premium toppings
5. Regular toppings
6. Sauces
7. Extras
8. Dorado option 🔥

---

## 🏗️ Project Design

<div align="center">
  <img src="src/main/resources/Priceable%20Order%20Class%20Architecture-2026-11-30-170548.png" alt="Class diagram" width="700">
</div>

| Class | Role |
|---|---|
| `Priceable` *(interface)* | Implemented by `Burrito`, `Drink` and `Side` |
| `Burrito` | Size, tortilla, toppings, Dorado option |
| `SignatureBurrito` | Extends `Burrito` with preset toppings |
| `Topping` *(abstract)* | Parent of `MeatTopping`, `PremiumTopping`, `RegularTopping`, `Sauce` |
| `Drink`, `Side` | Drinks and side items |
| `Order` | Holds items, calculates total, checks the order rules |
| `ReceiptWriter` | Saves receipts to the `receipts/` folder |
| `Menu` | Stores menu items and prices |
| `UserInterface` | Handles all screens and user input |

---

## 📁 Project Structure

```
TheBurritoPlace/
├── pom.xml
├── README.md
├── receipts/                  ← saved receipt files
└── src/
    └── main/
        ├── java/org/example/  ← source code
        └── resources/         ← class diagram & menu images
```

---

## 📸 Screenshots

> 🚧 *Coming soon:* home screen, order screen, checkout and a sample receipt.

<!-- Add your screenshots like this:
![Home Screen](src/main/resources/screenshots/home.png)
-->

---

## 🚀 Future Improvements

- [ ] 🌐 Online ordering
- [ ] 🌯 More signature burritos and a combo meal option
- [ ] 📊 Saving order history and daily sales totals

---

## 🙏 Acknowledgements

Built as **Capstone 2** for **[Your Program]**. Thanks to my instructor for approving the Version 7.2 Y project.

<div align="center">

---

Made with ❤️ and 🌯 by **Pablo Rangel**

</div>
