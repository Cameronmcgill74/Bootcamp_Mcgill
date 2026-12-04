# Taco POS System

## Project Description

The Taco POS System is a Java console-based application that allows
customers to build customized taco orders, select toppings, add drinks
and sides, and complete their purchase.

The application automatically calculates prices based on the selected
items and saves a receipt after checkout.

## Features

- Create customized tacos and burritos.
- Select different sizes and shell types.
- Add meat, cheese, and regular toppings.
- Calculate additional charges for extra toppings.
- Add drinks and chips and salsa to an order.
- Calculate the total price of an order.
- Generate and save receipts.
- Handle invalid user input.

## UML Class Diagram

![Taco POS UML Diagram](java/uml-diagram.png)
## Code Breakdown

### Taco Class
The Taco class is responsible for creating customized tacos.
It stores the taco size, shell type, and selected toppings.
It also calculates the total price of the taco.

### Topping Class
The Topping class stores the topping name, topping type,
and whether the customer requested an extra portion.
It calculates additional charges based on the taco size
and topping type.

### Drink Class
The Drink class stores the drink name and size.
The price is determined by the selected drink size.

### ChipsAndSalsa Class
The ChipsAndSalsa class represents a side item with
a set price.

### Order Class
The Order class manages all products added to an order.
It calculates the total price by combining the prices
of each product.

### ReceiptManager Class
The ReceiptManager class generates and saves receipts
after an order is completed.

### Enums
Enums are used to organize fixed options throughout
the application.

- TacoSize: Available taco and burrito sizes.
- ShellType: Available shell options.
- ToppingType: Meat, cheese, and regular toppings.
- DrinkSize: Available drink sizes.

## Object-Oriented Programming

This project uses object-oriented programming to keep
the application organized by separating responsibilities
into different classes.

Each class handles a specific part of the ordering
process, making the code easier to maintain, test,
and update.

## Interesting Piece of Code

One of the most interesting parts of this project is
the topping pricing system.

The getPrice() method determines the additional cost
of a topping based on its type, portion, and taco size.

This allows the application to calculate customized
orders without manually entering prices for every
possible combination.

## Future Improvements

- Add a graphical user interface.
- Add a database to store previous orders.
- Add additional menu items.
- Add discounts and promotional offers.
- Add multiple payment options.



## Test Cases


| Test ID | Test Case | Expected Result |
|---------|-----------|-----------------|
| TC-01 | [ ] Extra Carne Asada - Single Taco | Correct extra meat price |
| TC-02 | [ ] Extra Carne Asada - Three Tacos | Correct extra meat price |
| TC-03 | [ ] Extra Carne Asada - Burrito | Correct extra meat price |
| TC-04 | [ ] Extra Cheddar - Single Taco | Correct extra cheese price |
| TC-05 | [ ] Extra Cheddar - Three Tacos | Correct extra cheese price |
| TC-06 | [ ] Extra Cheddar - Burrito | Correct extra cheese price |
| TC-07 | [ ] Regular Lettuce Topping | No additional charge |
| TC-08 | [ ] Create Single Taco | Taco created successfully |
| TC-09 | [ ] Add Chicken Topping | Chicken added successfully |
| TC-10 | [ ] Add Extra Cheese | Cheese added with additional charge |
| TC-11 | [ ] Calculate Taco Price | Correct taco total |
| TC-12 | [ ] Create Medium Sprite | Correct medium drink price |
| TC-13 | [ ] Create Chips and Salsa | Correct side item price |
| TC-14 | [ ] Add Taco to Order | Taco added successfully |
| TC-15 | [ ] Add Drink to Order | Drink added successfully |
| TC-16 | [ ] Add Chips and Salsa to Order | Side added successfully |
| TC-17 | [ ] Calculate Order Total | Correct combined product total |
| TC-18 | [ ] Generate and Save Receipt | Receipt saved successfully |
