package com.k2635700.freshmart.strategy;

public interface K2635700_PricingStrategy {

    double getDiscountRate();

    double getTaxRate();

    double getDeliveryFee();
}