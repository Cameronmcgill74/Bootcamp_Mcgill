USE cardealershipdatabase;

SELECT *
FROM sales_contracts
WHERE dealership_id = 2
AND sale_date BETWEEN '2026-12-01' AND '2026-12-31';