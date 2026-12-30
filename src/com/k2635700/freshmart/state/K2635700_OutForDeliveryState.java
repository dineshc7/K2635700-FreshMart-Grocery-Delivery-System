package com.k2635700.freshmart.state;

import com.k2635700.freshmart.models.K2635700_Order;

public class K2635700_OutForDeliveryState implements K2635700_OrderState {

    @Override
    public void nextState(K2635700_Order order) {
        order.setState(new K2635700_DeliveredState());
        order.getSubject().notifyObservers("Order Delivered");
        System.out.println("Order Delivered");
    }

    @Override
    public void cancelOrder(K2635700_Order order) {
        System.out.println("Cancellation Not Allowed");
    }

    @Override
    public String getStatus() {
        return "Out For Delivery";
    }
}