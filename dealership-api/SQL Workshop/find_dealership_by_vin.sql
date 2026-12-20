USE cardealershipdatabase;

SELECT dealerships.*
FROM dealerships
JOIN inventory
ON dealerships.dealership_id = inventory.dealership_id
WHERE inventory.VIN = '1001';