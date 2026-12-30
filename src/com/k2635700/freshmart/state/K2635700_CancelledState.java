package com.k2635700.freshmart.state;

import com.k2635700.freshmart.models.K2635700_Order;

public class K2635700_CancelledState
        implements K2635700_OrderState {

    @Override
    public void nextState(
            K2635700_Order order) {

        System.out.println(
                "Cancelled Order Cannot Change State");
    }

    @Override
    public void cancelOrder(
            K2635700_Order order) {

        System.out.println(
                "Order Already Cancelled");
    }

    @Override
    public String getStatus() {
        return "Cancelled";
    }
}