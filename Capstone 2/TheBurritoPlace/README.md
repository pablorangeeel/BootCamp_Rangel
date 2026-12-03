<div align="center">

# 🌯 The Burrito Place

### Point of Sale (POS) Application — Capstone 2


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
- [Project Structure](#-project-structure)
- [Screenshots](#-screenshots)
- [Future Improvements](#-future-improvements)
- [Acknowledgements](#-acknowledgements)

---

## 🌮 About the Project

**The Burrito Place** is a console-based point of sale application for a Mexican-style burrito shop. It replaces taking orders on paper by letting a customer **build a custom order step by step**, review it, and check out. When an order is confirmed, a **receipt is saved to a file**.



<div align="center">
</div>

---

## ✨ Features

| | Feature |
|---|---|
| 🏠 | Home screen that keeps running until the user chooses to exit |
| 📏 | Burritos in 3 sizes: **Mini**, **Regular**, **Grande** |
| 🫓 | Tortillas: Flour, Whole Wheat, Spinach, Jalapeño-Cheddar |
| 🔥 | Special option: **"Make it Dorado"** (griddled crispy) |
| 🥤 | Drinks in 3 sizes (Small, Medium, Large) and main sides |
| 💵 | Checkout shows every item, all toppings and the total cost |
| 💾 | Confirm saves a receipt file — Cancel deletes the order |

Receipts are saved in the `receipts/` folder, named by date and time:

```
```

---

## 💲 Menu & Prices

### 🌯 Burritos

| Item | Mini | Regular | Grande |
|---|:---:|:---:|:---:|
| **Burrito** (any tortilla) | $8.00 | $10.50 | $13.00 |
| **Meat** (premium) | $1.00 | $2.00 | $3.00 |
| ↳ Extra meat | $0.50 | $1.00 | $1.50 |
| Regular toppings | Included | Included | Included |
| Sauces | Included | Included | Included |
| Dorado option 🔥 | Included | Included | Included |

### 🥤 Drinks & Sides

| Item | Small | Medium | Large |
|---|:---:|:---:|:---:|

---

## ▶️ How to Run


```bash
# 1. Clone the repo
git clone https://github.com/pablorangeeel/BootCamp_Rangel.git

# 2. Go into the project
cd "BootCamp_Rangel/Capstone 2/TheBurritoPlace"

# 3. Build and run
mvn compile
mvn exec:java -Dexec.mainClass="org.example.Main"
```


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
│  2) Add Drink            │
│  3) Add Main Side        │
│  4) Checkout             │
│  0) Cancel Order         │
└────────────┬─────────────┘
             ▼
┌──────────────────────────┐
│         CHECKOUT         │
└──────────────────────────┘
```


5. Regular toppings
6. Sauces

---

## 🏗️ Project Design

<div align="center">
</div>

|---|---|

---

## 📁 Project Structure

```
TheBurritoPlace/
├── pom.xml
├── README.md
```

---

## 📸 Screenshots


<!-- Add your screenshots like this:
![Home Screen](src/main/resources/screenshots/home.png)
-->

---

## 🚀 Future Improvements

- [ ] 🌯 More signature burritos and a combo meal option
- [ ] 📊 Saving order history and daily sales totals

---

## 🙏 Acknowledgements

Built as **Capstone 2** for **[Your Program]**. Thanks to my instructor for approving the Version 7.2 Y project.

<div align="center">

---

Made with ❤️ and 🌯 by **Pablo Rangel**

</div>
