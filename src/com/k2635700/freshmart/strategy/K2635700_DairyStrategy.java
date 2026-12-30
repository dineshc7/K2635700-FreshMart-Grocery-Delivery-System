package com.k2635700.freshmart.strategy;

public class K2635700_DairyStrategy
        implements K2635700_PricingStrategy {

    @Override
    public double getDiscountRate() {
        return 0.08;
    }

    @Override
    public double getTaxRate() {
        return 0.08;
    }

    @Override
    public double getDeliveryFee() {
        return 400;
    }
}