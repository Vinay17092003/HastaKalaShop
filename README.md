# 🏪 Hasta-Kala Shop

> A smart micro-sales analytics app for artisans — built with Android (Jetpack Compose) + Kotlin

---

## 📱 About the App

**Hasta-Kala Shop** is an Android application designed to help artisans and small craft shop owners manage their business efficiently. It helps track sales, monitor stock levels, analyze best-selling products, and view income reports — all without needing internet or any complex setup.

---

## 🎯 Problem Statement

Artisans making small crafts (e.g., Banana fiber bags, keychains, wallets) often struggle with inventory management. They don't know which color or design is best-selling, leading to overproduction of slow-moving items and dead stock.

**Hasta-Kala Shop** solves this by providing a simple billing and analytics tool that helps artisans make smarter production decisions.

---

## ✨ Features

| Feature | Description |
|---|---|
| 📝 **Quick Bill** | Select item and color — price is auto-fetched. Save sale instantly |
| 📊 **Best Seller** | Pie chart showing top-selling products and colors |
| ⚠️ **Stock Alert** | Real-time stock tracking with low stock warnings |
| 💰 **Income Log** | Daily, weekly, and monthly income reports |
| ✏️ **Update Items** | Add new items, set prices, and delete items |

---

## 🛠️ Tech Stack

| Technology | Usage |
|---|---|
| **Kotlin** | Primary programming language |
| **Jetpack Compose** | Modern UI toolkit |
| **SharedPreferences** | Local data storage |
| **MPAndroidChart** | Pie charts and analytics |
| **Android Studio** | IDE |
| **Min SDK** | API 24 (Android 7.0) |
| **Target SDK** | API 35 |

---

## 📂 Project Structure

```
HastaKalaShop/
├── app/
│   └── src/main/java/com/example/hastakalashop/
│       ├── MainActivity.kt          # App entry point + Dashboard
│       ├── SalesManager.kt          # Data management (SharedPreferences)
│       ├── QuickBillScreen.kt       # Sales billing screen
│       ├── BestSellerScreen.kt      # Analytics + Pie chart screen
│       ├── StockAlertScreen.kt      # Stock monitoring screen
│       ├── IncomeLogScreen.kt       # Income reports screen
│       └── UpdateItemsScreen.kt     # Item management screen
```

---

## 📸 App Screens

### 🏠 Dashboard
- Beautiful 2x2 grid layout
- Quick access to all 5 features
- Clean and artisan-friendly UI

### 📝 Quick Bill
- Select item and color
- Price auto-loaded from item list
- One-tap sale saving
- Shows selected item summary

### 📊 Best Seller
- Dynamic pie chart of all sold items
- Top products list with percentage
- Updates in real-time after each sale

### ⚠️ Stock Alert
- All items displayed with remaining stock
- Red border for low stock (≤ 2 items)
- Green border for safe stock
- Filter by category (Bag / Keychain / Wallet)

### 💰 Income Log
- Today's income (resets daily automatically)
- Weekly income total
- Monthly income total
- Total sales count

### ✏️ Update Items
- View all current items with prices
- Add new custom items with name, color, price
- Delete any item (updates all screens automatically)

---

## 🗃️ Default Items

| Item | Colors | Price Range |
|---|---|---|
| **Bag** | Red, Blue, Green, Yellow | ₹250 — ₹450 |
| **Keychain** | Red, Blue, Green, Yellow | ₹50 — ₹100 |
| **Wallet** | Red, Blue, Green, Yellow | ₹250 — ₹450 |

---

## 💾 Data Storage

This app uses **Android SharedPreferences** for local data storage:

- No internet required ✅
- No external database needed ✅
- Data persists across app restarts ✅
- Daily income auto-resets every day ✅
- Weekly and monthly data stored separately ✅

---

## 🚀 Getting Started

### Prerequisites
- Android Studio (Latest version)
- Android Emulator or Physical Device (API 24+)
- JDK 11 or above

### Installation

1. **Clone the repository**
```bash
git clone https://github.com/YOUR_USERNAME/HastaKalaShop.git
```

2. **Open in Android Studio**
```
File → Open → Select HastaKalaShop folder
```

3. **Wait for Gradle sync to complete**

4. **Run the app**
```
Click ▶️ Run button or press Shift + F10
```

---

## 📦 Dependencies

```kotlin
// Jetpack Compose
implementation(platform("androidx.compose:compose-bom:2024.09.00"))
implementation("androidx.compose.ui:ui")
implementation("androidx.compose.material3:material3")

// MPAndroidChart
implementation("com.github.PhilJay:MPAndroidChart:v3.1.0")

// Navigation
implementation("androidx.navigation:navigation-compose:2.7.7")

// RecyclerView
implementation("androidx.recyclerview:recyclerview:1.3.2")
```

---

## 🎯 Impact Goals

- **Business Intelligence** — Giving micro-entrepreneurs the same data power as big retailers
- **Waste Reduction** — Reducing production of unsold goods
- **Growth Mindset** — Encouraging artisans to track business progress
- **Health Equity** — Empowering local artisans with digital tools

---

## 👨‍💻 Development

This project was developed as part of an **Android App Development Internship** using **GenAI** tools.

- **Platform** — Android
- **Language** — Kotlin
- **Architecture** — Single Activity with Jetpack Compose
- **Storage** — SharedPreferences (No DB required)

---

## 📄 License

```
MIT License

Copyright (c) 2026 HastaKalaShop

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.
```

---

## 🙏 Acknowledgements

- **Jetpack Compose** — Modern Android UI toolkit by Google
- **MPAndroidChart** — Chart library by PhilJay
- **Android Studio** — Official Android IDE by Google

---

> **ಹಸ್ತಕಲಾ ಶಾಪ್** — Empowering artisans with smart technology! 🌟
