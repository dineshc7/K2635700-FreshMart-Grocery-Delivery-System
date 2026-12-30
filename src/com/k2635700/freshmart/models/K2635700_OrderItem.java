package com.k2635700.freshmart.models;

public class K2635700_OrderItem {

    private K2635700_Product product;
    private int quantity;

    public K2635700_OrderItem(
            K2635700_Product product,
            int quantity) {

        this.product = product;
        this.quantity = quantity;
    }

    public double calculateSubtotal() {
        return product.getUnitPrice() * quantity;
    }

    public K2635700_Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }
}