package com.k2635700.freshmart.state;

import com.k2635700.freshmart.models.K2635700_Order;

public class K2635700_DeliveredState
        implements K2635700_OrderState {

    @Override
    public void nextState(
            K2635700_Order order) {

        System.out.println(
                "Order Already Delivered");
    }

    @Override
    public void cancelOrder(
            K2635700_Order order) {

        System.out.println(
                "Delivered Orders Cannot Be Cancelled");
    }

    @Override
    public String getStatus() {
        return "Delivered";
    }
}