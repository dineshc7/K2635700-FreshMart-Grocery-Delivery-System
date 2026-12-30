package com.k2635700.freshmart.builder;

import java.time.LocalDate;

import com.k2635700.freshmart.models.K2635700_Customer;
import com.k2635700.freshmart.models.K2635700_Order;
import com.k2635700.freshmart.models.K2635700_Product;

public interface K2635700_OrderBuilder {

    K2635700_OrderBuilder setCustomer(
            K2635700_Customer customer);

    K2635700_OrderBuilder addProduct(
            K2635700_Product product,
            int quantity);

    K2635700_OrderBuilder setDeliveryDate(
            LocalDate date);

    K2635700_OrderBuilder setTimeSlot(
            String timeSlot);

    K2635700_Order build();
}