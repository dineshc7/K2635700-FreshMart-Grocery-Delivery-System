package com.k2635700.freshmart.decorator;

public class K2635700_BaseBill
        implements K2635700_BillComponent {

    private double productTotal;

    public K2635700_BaseBill(
            double productTotal) {

        this.productTotal = productTotal;
    }

    @Override
    public double calculate() {

        return productTotal;
    }
}