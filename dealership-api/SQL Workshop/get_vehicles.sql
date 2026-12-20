USE cardealershipdatabase;

SELECT vehicles.*
FROM vehicles
JOIN inventory
ON vehicles.VIN = inventory.VIN
WHERE inventory.dealership_id = 1;