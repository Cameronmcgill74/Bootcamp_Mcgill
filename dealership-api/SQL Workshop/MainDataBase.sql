DROP DATABASE IF EXISTS CarDealerShipDatabase;
CREATE DATABASE CarDealershipDatabase;
USE CarDealershipDatabase;

CREATE TABLE dealerships (
    dealership_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50),
    address VARCHAR(50),
    phone VARCHAR(12)
);

CREATE TABLE vehicles (
    VIN VARCHAR(17) PRIMARY KEY,
    year INT,
    make VARCHAR(50),
    model VARCHAR(50),
    vehicle_type VARCHAR(30),
    color VARCHAR(30),
    mileage INT,
    price DECIMAL(10,2),
    SOLD BOOLEAN DEFAULT FALSE
);

CREATE TABLE inventory (
    dealership_id INT,
    VIN VARCHAR(17) PRIMARY KEY,
    FOREIGN KEY (dealership_id)
        REFERENCES dealerships(dealership_id),
    FOREIGN KEY (VIN)
        REFERENCES vehicles(VIN)    
);

CREATE TABLE sales_contracts (
    id INT AUTO_INCREMENT PRIMARY KEY,
    VIN VARCHAR(17),
    dealership_id INT,
    customer_name VARCHAR(50),
    sale_date DATE,
    sale_price DECIMAL(10,2),
    FOREIGN KEY (VIN)
        REFERENCES vehicles(VIN),
    FOREIGN KEY (dealership_id)
    REFERENCES dealerships(dealership_id)    

);

INSERT INTO dealerships (name, address, phone)
VALUES
('Smoke Run Motors', 'Charlotte, NC', '704-555-0101'),
('Queen City Auto', 'Charlotte, NC', '704-555-0102'),
('Carolina Performance', 'Rock Hill, SC', '803-555-0103');

INSERT INTO vehicles
(VIN, year, make, model, vehicle_type, color, mileage, price, SOLD)
VALUES
('1001', 1992, 'Lexus', 'SC400', 'Coupe', 'Black', 150000, 5000.00, FALSE),
('1002', 2002, 'Chevrolet', 'Corvette', 'Coupe', 'Red', 85000, 15000.00, FALSE),
('1003', 2015, 'Ford', 'Mustang', 'Coupe', 'Red', 75000, 22000.00, FALSE),
('1004', 2010, 'Chevrolet', 'Camaro', 'Coupe', 'Black', 95000, 18000.00, FALSE),
('1005', 2002, 'Pontiac', 'Firebird', 'Coupe', 'White', 110000, 12000.00, FALSE),
('1006', 2018, 'Dodge', 'Charger', 'Sedan', 'Gray', 65000, 25000.00, TRUE),
('1007', 2006, 'Infiniti', 'M35', 'Sedan', 'Silver', 155000, 4500.00, FALSE),
('1008', 2015, 'Ford', 'Mustang', 'Coupe', 'Red', 60000, 24000.00, FALSE),
('1009', 2019, 'Chevrolet', 'Silverado', 'Truck', 'White', 80000, 32000.00, TRUE),
('1010', 2008, 'Chevrolet', 'Corvette', 'Coupe', 'Blue', 70000, 23000.00, FALSE);


INSERT INTO inventory (dealership_id, VIN)
VALUES
    (1, '1001'),
    (1, '1002'),
    (1, '1003'),
    (2, '1004'),
    (2, '1005'),
    (2, '1007'),
    (3, '1008'),
    (3, '1010');

INSERT INTO sales_contracts
(VIN, dealership_id, customer_name, sale_date, sale_price)
VALUES
    ('1006', 2, 'John Smith', '2026-12-01', 25000.00),
    ('1009', 3, 'James Brown', '2026-12-05', 32000.00);



