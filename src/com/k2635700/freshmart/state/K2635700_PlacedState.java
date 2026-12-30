package com.k2635700.freshmart.state;

import com.k2635700.freshmart.models.K2635700_Order;

public class K2635700_PlacedState implements K2635700_OrderState {

    @Override
    public void nextState(K2635700_Order order) {
        order.setState(new K2635700_OutForDeliveryState());
        order.getSubject().notifyObservers("Order is Out For Delivery");
        System.out.println("Order moved to Out For Delivery");
    }

    @Override
    public void cancelOrder(K2635700_Order order) {
        order.setState(new K2635700_CancelledState());
        order.getSubject().notifyObservers("Order has been Cancelled");
        System.out.println("Order Cancelled");
    }

    @Override
    public String getStatus() {
        return "Placed";
    }
}