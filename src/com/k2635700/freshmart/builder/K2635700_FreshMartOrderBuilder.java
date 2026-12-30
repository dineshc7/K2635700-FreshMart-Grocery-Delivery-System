package com.k2635700.freshmart.builder;

import java.time.LocalDate;

import com.k2635700.freshmart.models.K2635700_Customer;
import com.k2635700.freshmart.models.K2635700_Order;
import com.k2635700.freshmart.models.K2635700_OrderItem;
import com.k2635700.freshmart.models.K2635700_Product;

public class K2635700_FreshMartOrderBuilder
        implements K2635700_OrderBuilder {

    private K2635700_Order order;

    public K2635700_FreshMartOrderBuilder() {

        order = new K2635700_Order();
    }

    @Override
    public K2635700_OrderBuilder setCustomer(
            K2635700_Customer customer) {

        order.setCustomer(customer);

        return this;
    }

    @Override
    public K2635700_OrderBuilder addProduct(
            K2635700_Product product,
            int quantity) {

        if (!product.isAvailable()) {

            throw new IllegalArgumentException(
                    "Product out of stock");
        }

        order.addItem(
                new K2635700_OrderItem(
                        product,
                        quantity));

        return this;
    }

    @Override
    public K2635700_OrderBuilder setDeliveryDate(
            LocalDate date) {

        if (date.equals(LocalDate.now())) {

            throw new IllegalArgumentException(
                    "Same day delivery not allowed");
        }

        order.setDeliveryDate(date);

        return this;
    }

    @Override
    public K2635700_OrderBuilder setTimeSlot(
            String timeSlot) {

        order.setTimeSlot(timeSlot);

        return this;
    }

    @Override
    public K2635700_Order build() {

        if (order.getCustomer() == null) {

            throw new IllegalStateException(
                    "Customer required");
        }

        if (order.getItems().isEmpty()) {

            throw new IllegalStateException(
                    "At least one product required");
        }

        if (order.getDeliveryDate() == null) {

            throw new IllegalStateException(
                    "Delivery date required");
        }

        if (order.getTimeSlot() == null
                || order.getTimeSlot().isBlank()) {

            throw new IllegalStateException(
                    "Time slot required");
        }

        return order;
    }
}