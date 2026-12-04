package org.example;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
public class Order {

    private List<Product> products;

    public Order() {
        this.products = new ArrayList<>();
    }
        public void addProduct(Product product) {
        products.add(product);
        }
        public  List<Product> getProducts(){
        return products;
        }
        // loop through each product and add its price to the order total
        public BigDecimal getTotal() {
            BigDecimal total = BigDecimal.ZERO;

            for (Product product : products) {
                total = total.add(product.getPrice());
            }
            return total;
        }
}
