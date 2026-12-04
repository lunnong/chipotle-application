# Chipotle Point of Sale Application

## Overview

The Chipotle Point of Sale Application is a Java-based desktop application, built with Swing, that lets a cashier take customer orders for a Chipotle-style restaurant. Customers can build custom bowls, burritos, and salads, add drinks and sides, and review their order and total before checking out.

Each confirmed order is saved as a receipt file in a `receipts` folder, named by the date and time the order was placed.

## Features

### Order Management

- Start a new order from the home screen
- Add entrees, drinks, and sides to an order
- View items in the order, with the most recently added item last
- Remove any item, drink, or side from the order
- Cancel an order at any time
- Checkout requires at least one product that costs money, so free toppings alone cannot be ordered

### Entree Builder

- Choose a type: Bowl, Burrito, or Salad
- Choose a size: Kid's Size ($6.00), Standard Size ($7.50), or Lunn's Size ($10.00)
- Choose one meat, or none: Steak, Chicken, Barbacoa, Carnitas, or Sofritas (priced by size)
- Choose any number of premium toppings: Guacamole, Queso, and Vinaigrette (priced by size)
- Choose any number of included toppings: White Rice, Brown Rice, Black Beans, Pinto Beans, Fajita Veggies, four salsas, Sour Cream, Cheese, and Lettuce
- Double any meat or premium topping, which doubles its price
- Add extra of any included topping at no charge
- Choose one special option that depends on the type:
  * Bowl: Tortilla on the side
  * Burrito: Double tortilla
  * Salad: No dressing
- Salads include a free vinaigrette, which "No dressing" removes
- See the item price update live as options are selected

### Drinks and Sides

- Drinks come in Small ($2.95), Medium ($3.95), and Large ($4.95) in eight flavors
- Chips are available as a main side ($2.75)
- Any meat, premium topping, or free topping can be ordered on the side, even without an entree

### Receipts

- Checkout displays the full receipt, with every item, its toppings, and the total
- Confirming an order saves a receipt file to the `receipts` folder
- Receipt files are named `yyyyMMdd-HHmmss.txt` (for example, `20261204-112415.txt`)
- If a receipt cannot be saved, the order is kept so the customer can try again

## Technologies Used

- Java
- Java Swing (`JFrame`, `CardLayout`, `JDialog`, custom list renderers)
- Object-Oriented Programming (inheritance, polymorphism, abstraction, interfaces)
- Enums with fields and methods
- Streams API
- Packages and layered architecture
- File I/O (`BufferedWriter`, `FileWriter`)
- Java Time API (`LocalDateTime`)
- Maven

## Project Structure

```
src/main/java/com/pluralsight/
├── Main.java
├── controller/
│   └── OrderController.java
├── data/
│   └── Menu.java
├── model/
│   ├── Priceable.java
│   ├── Product.java
│   ├── Item.java
│   ├── ItemType.java
│   ├── ItemSize.java
│   ├── Drink.java
│   ├── DrinkSize.java
│   ├── Chips.java
│   ├── Order.java
│   ├── ReceiptFormat.java
│   └── toppings/
│       ├── Topping.java
│       ├── PaidTopping.java
│       ├── Meat.java
│       ├── PremiumTopping.java
│       └── RegularTopping.java
├── service/
│   └── ReceiptWriter.java
└── ui/
    ├── MainFrame.java
    ├── Navigator.java
    ├── Screen.java
    ├── ScreenName.java
    ├── components/
    │   ├── MeatSelector.java
    │   └── ToppingSelector.java
    ├── dialogs/
    │   ├── ProductDialog.java
    │   ├── AddItemDialog.java
    │   ├── AddDrinkDialog.java
    │   └── AddSideDialog.java
    └── panels/
        ├── HomePanel.java
        ├── OrderPanel.java
        └── CheckoutPanel.java
```

### Class Responsibilities

| Class                | Responsibility                                                              |
| -------------------- | --------------------------------------------------------------------------- |
| Main                 | Application entry point                                                     |
| OrderController      | Holds the current order and handles starting, adding, removing, and confirming |
| Menu                 | Menu options (meats, toppings, sides, drink flavors)                        |
| Priceable            | Interface for anything with a price                                         |
| Product              | Interface for anything that can be ordered and printed on a receipt         |
| Item                 | An entree with a type, size, toppings, and special option                   |
| ItemType             | Bowl, Burrito, or Salad, with each type's special option                    |
| ItemSize             | Kid's, Standard, or Lunn's size                                             |
| Drink                | A drink with a size and flavor                                              |
| DrinkSize            | Small, Medium, or Large, with each size's price                             |
| Chips                | The chips main side                                                         |
| Order                | A list of products with the total, validation, and receipt text             |
| ReceiptFormat        | Shared receipt formatting (indentation and prices)                          |
| Topping              | Abstract base class for all toppings                                        |
| PaidTopping          | Abstract topping that is priced by size and can be doubled                  |
| Meat                 | A meat topping                                                              |
| PremiumTopping       | A premium topping such as guacamole, queso, or vinaigrette                  |
| RegularTopping       | A free topping that is included with the entree                             |
| ReceiptWriter        | Formats the receipt and saves it to a file                                  |

## Diagrams and Screenshots

### Class Diagram

![Class Diagram](docs/chipotle-class-diagram.png)


## How to Run

### Prerequisites

- Java JDK 27 (the version set in `pom.xml`)
- An IDE such as IntelliJ IDEA

### Running the Application

1. Clone or download the project.
2. Open the project in IntelliJ IDEA and let Maven load.
3. Run the `Main` class.
4. Click **New Order** and build an order.
5. Confirm the order at checkout, then find the receipt in the `receipts` folder in the project directory (it is created automatically).

### Example Receipt

```
================================
     CHIPOTLE MEXICAN GRILL
   December 4, 2026  11:24 AM
================================

Bowl
   Standard Size (7.50)
   Chicken (3.00)
      Double (3.00)
   Guacamole (1.50)
   White Rice
Medium Iced Tea (3.95)
Chips (2.75)

Total: 21.70

================================
   Thank you for your order!
================================
```

## Future Improvements

- [x] Graphical User Interface (GUI) using Java Swing
- [ ] Signature items
  * Pre-built entrees (like a house bowl) that the customer can then customize
- [ ] Edit an entree after it has been added to the order
- [ ] Unit tests for pricing and order validation

## Author: Lunn Ong

Created as a Java capstone project to demonstrate:

- Java fundamentals
- Object-oriented design
- Inheritance, polymorphism, abstraction, and interfaces
- Enums and the Streams API
- Package organization and layered architecture
- File persistence
- Swing fundamentals
- UML class diagrams
