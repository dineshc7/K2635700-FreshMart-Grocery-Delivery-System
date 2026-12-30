package com.k2635700.freshmart.decorator;

public class K2635700_DiscountDecorator
        extends K2635700_BillDecorator {

    private double discountRate;

    public K2635700_DiscountDecorator(
            K2635700_BillComponent component,
            double discountRate) {

        super(component);

        this.discountRate = discountRate;
    }

    @Override
    public double calculate() {

        double amount =
                component.calculate();

        double discount =
                amount * discountRate;

        return amount - discount;
    }
}