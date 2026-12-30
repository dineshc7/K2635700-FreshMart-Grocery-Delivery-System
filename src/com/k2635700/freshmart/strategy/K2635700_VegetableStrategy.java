package com.k2635700.freshmart.strategy;

public class K2635700_VegetableStrategy
        implements K2635700_PricingStrategy {

    @Override
    public double getDiscountRate() {
        return 0.05;
    }

    @Override
    public double getTaxRate() {
        return 0.05;
    }

    @Override
    public double getDeliveryFee() {
        return 300;
    }
}