USE CarDealershipDatabase;

SELECT dealerships.name,
       SUM(sales_contracts.sale_price) AS total_sales
FROM dealerships
JOIN sales_contracts
    ON dealerships.dealership_id = sales_contracts.dealership_id
GROUP BY dealerships.name
ORDER BY total_sales DESC;