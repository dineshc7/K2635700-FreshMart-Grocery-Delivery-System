package com.k2635700.freshmart.decorator;

public class K2635700_TaxDecorator
        extends K2635700_BillDecorator {

    private double taxRate;

    public K2635700_TaxDecorator(
            K2635700_BillComponent component,
            double taxRate) {

        super(component);

        this.taxRate = taxRate;
    }

    @Override
    public double calculate() {

        double amount =
                component.calculate();

        return amount + (amount * taxRate);
    }
}