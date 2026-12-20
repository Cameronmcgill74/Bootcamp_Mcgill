# Car Dealership API

## Project Description
A RESTful API built using Java, Spring Boot,
and MySQL that allows users to manage and
search vehicles in a dealership database.

## Technologies Used
- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Maven

## Features
- View all vehicles and dealerships
- Search vehicles by VIN
- Search by price, make, model, year,
  color, mileage, and vehicle type
- Add new vehicles
- Update existing vehicles
- Delete vehicles

## Database
The SQL Workshop folder contains the SQL
script used to create the dealership database.

## Interesting Piece of Code

```java
findByPriceBetween(min, max);
```

I found this code interesting because Spring
Data JPA allows me to search for vehicles
within a specific price range without having
to manually write a SQL query.

## Screenshots

### All Vehicles

![ALL Vehicles](all-vehicles.png)

### Successfully Adding a Vehicle
![Successfully Adding a vehicle](vehicle-added.png)
## Author
