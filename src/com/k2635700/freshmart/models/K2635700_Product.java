package com.k2635700.freshmart.models;

public class K2635700_Product {

    private String productId;
    private String productName;
    private String category;
    private double unitPrice;
    private int stockQuantity;
    private String stockStatus;

    public K2635700_Product(
            String productId,
            String productName,
            String category,
            double unitPrice,
            int stockQuantity,
            String stockStatus) {

        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.unitPrice = unitPrice;
        this.stockQuantity = stockQuantity;
        this.stockStatus = stockStatus;
    }

    public String getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public String getCategory() {
        return category;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public String getStockStatus() {
        return stockStatus;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public void setStockStatus(String stockStatus) {
        this.stockStatus = stockStatus;
    }

    public boolean isAvailable() {
        return stockStatus.equalsIgnoreCase("In Stock")
                && stockQuantity > 0;
    }

    @Override
    public String toString() {

        return String.format(
                "%s | %s | %s | Rs %.2f",
                productId,
                productName,
                category,
                unitPrice);
    }
}