# Grocery List Manager (Java Console Application)

This project is a **Java console-based Grocery List Manager** that demonstrates core concepts from **Object-Oriented Programming (OOP)**, **Collections**, **Generics**, **File I/O**, **Exceptions**, **Recursion**, **Bitwise operations**, and **Regular Expressions**.

It allows a user to:

- Add **perishable** and **non-perishable** items
- Remove items
- Update item quantities
- Search items
- Display all items with a calculated total quantity
- Save/load the grocery list using **serialization**
- Export a text report

---

## Features

- 🎯 **Add Items**
  - Perishable items with expiry date  
  - Non-perishable items with shelf life (in months)

- 🗑 **Remove Items**
  - Remove an item by name (case-insensitive)

- ✏ **Update Quantity**
  - Update the quantity of an existing item with validation

- 🔍 **Search Items**
  - Search using a `Map<String, GroceryItem>` for O(1) lookup

- 📋 **Display Items**
  - Nicely formatted list with:
    - Each item’s normalized name
    - Quantity
    - Category (perishable / non-perishable details)
    - Total quantity (computed using recursion)
    - Total items created (static counter)

- 💾 **Persistence**
  - Save the full `GroceryList` to a `.ser` file (binary serialization)
  - Load it back from disk
  - Export a human-readable text report

- 🧪 **Validation & Error Handling**
  - Custom exceptions:
    - `ItemNotFoundException`
    - `InvalidQuantityException`
    - `InvalidItemNameException`
  - Input validation using **regular expressions** for item names
  - Graceful handling of invalid input via `try/catch`

- 🧮 **Algorithms & Data Structures**
  - Uses **List**, **Map**, **Set**
  - **1D array** + sorting + binary search for item names
  - **2D array** demo for weekly quantity matrix
  - Recursive total quantity calculation
  - Bitwise check for “power of two” (`isPowerOfTwo`)

---

## Technologies & Concepts Demonstrated

- **OOP**
  - `abstract class` (`GroceryItem`)
  - `interface` (`Discountable`)
  - Inheritance (`PerishableItem`, `NonPerishableItem`)
  - Polymorphism (`applyDiscount`, `getCategory`)

- **Interfaces & Abstraction**
  - `GroceryItem` implements `Serializable` and `Discountable`
  - `applyDiscount` defined in `Discountable`, implemented in `GroceryItem`

- **Generics**
  - `Box<T>` – a simple generic container
  - Use of generic collections: `List<GroceryItem>`, `Map<String, GroceryItem>`, `Set<String>`

- **Collections Framework**
  - `ArrayList`, `HashMap`, `HashSet`

- **Exceptions**
  - Custom checked exceptions:
    - `ItemNotFoundException`
    - `InvalidQuantityException`
    - `InvalidItemNameException`

- **File I/O & Serialization**
  - `FileHandler` class:
    - `saveToFile(GroceryList, String)`
    - `loadFromFile(String)`
    - `exportReportToText(GroceryList, String)`
  - Uses `ObjectOutputStream`, `ObjectInputStream`, `BufferedWriter`, `FileWriter`

- **Strings & Regex**
  - `normalizedName()` using `StringBuilder`
  - Name validation using `Pattern` and `Matcher`:
    - Only alphabets and spaces allowed (`^[A-Za-z ]+$`)

- **Other Concepts**
  - Recursion (`totalQuantityRecursive`)
  - Bitwise trick (`isPowerOfTwo`)
  - Static fields & methods (`totalItemsCreated`, `getTotalItemsCreated`)

---

## Project Structure

All classes are in a single source file for simplicity:

- `Discountable` – Interface for applying discounts  
- `GroceryItem` – Abstract base class for grocery items  
- `PerishableItem` – Subclass of `GroceryItem` with `expiryDate`  
- `NonPerishableItem` – Subclass of `GroceryItem` with `shelfLifeMonths`  
- `ItemNotFoundException` – Custom exception  
- `InvalidQuantityException` – Custom exception  
- `InvalidItemNameException` – Custom exception  
- `Box<T>` – Generic utility wrapper  
- `GroceryList` – Manages the list of items (core data structure)  
- `FileHandler` – Handles saving/loading/exporting  
- `GroceryListManager` – **Main class** with `public static void main`

---

## How to Run

### Prerequisites

- Java Development Kit (**JDK 8+**) installed
- A terminal / command prompt

### 1. Compile

Save the code in a file named **`GroceryListManager.java`**.

Then run:

```bash
javac GroceryListManager.java
