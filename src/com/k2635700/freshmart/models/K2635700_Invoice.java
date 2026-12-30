package com.k2635700.freshmart.models;

public class K2635700_Invoice {

    private String invoiceId;

    private K2635700_Order order;

    private double finalAmount;

    public K2635700_Invoice(
            String invoiceId,
            K2635700_Order order,
            double finalAmount) {

        this.invoiceId = invoiceId;
        this.order = order;
        this.finalAmount = finalAmount;
    }

    public String getInvoiceId() {
        return invoiceId;
    }

    public double getFinalAmount() {
        return finalAmount;
    }

    public K2635700_Order getOrder() {
        return order;
    }
}