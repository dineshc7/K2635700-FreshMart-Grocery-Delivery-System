package com.k2635700.freshmart.services;

import java.util.ArrayList;
import java.util.List;

import com.k2635700.freshmart.models.K2635700_Product;

public class K2635700_InventoryManager {

    private List<K2635700_Product> products;

    public K2635700_InventoryManager() {
        products = new ArrayList<>();
    }

    public void addProduct(
            K2635700_Product product) {

        products.add(product);
    }

    public void removeProduct(
            String productId) {

        products.removeIf(
            p -> p.getProductId()
                    .equals(productId));
    }

    public List<K2635700_Product> getProducts() {
        return products;
    }

    public void displayProducts() {

        for (K2635700_Product p : products) {

            System.out.println(p);
        }
    }

    public K2635700_Product searchById(String productId) {

    for (K2635700_Product product : products) {

        if (product.getProductId()
                .equalsIgnoreCase(productId)) {

            return product;
        }
    }

    return null;
    }

    public K2635700_Product searchByName(String productName) {

    for (K2635700_Product product : products) {

        if (product.getProductName()
                .equalsIgnoreCase(productName)) {

            return product;
        }
    }

    return null;
    }

    
}
