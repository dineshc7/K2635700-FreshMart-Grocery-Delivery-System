package com.k2635700.freshmart.decorator;

public class K2635700_DeliveryFeeDecorator
        extends K2635700_BillDecorator {

    private double deliveryFee;

    public K2635700_DeliveryFeeDecorator(
            K2635700_BillComponent component,
            double deliveryFee) {

        super(component);

        this.deliveryFee = deliveryFee;
    }

    @Override
    public double calculate() {

        return component.calculate()
                + deliveryFee;
    }
}