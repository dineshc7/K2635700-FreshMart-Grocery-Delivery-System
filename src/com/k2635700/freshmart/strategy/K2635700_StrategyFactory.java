package com.k2635700.freshmart.strategy;

public class K2635700_StrategyFactory {

    public static K2635700_PricingStrategy
    getStrategy(String category) {

        switch (category.toLowerCase()) {

            case "vegetables":
                return new K2635700_VegetableStrategy();

            case "fruits":
                return new K2635700_FruitStrategy();

            case "dairy":
                return new K2635700_DairyStrategy();

            case "household essentials":
                return new K2635700_HouseholdStrategy();

            default:
                throw new IllegalArgumentException(
                        "Invalid Category");
        }
    }
}