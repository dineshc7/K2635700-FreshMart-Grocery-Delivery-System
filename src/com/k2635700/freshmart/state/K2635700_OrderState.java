package com.k2635700.freshmart.state;

import com.k2635700.freshmart.models.K2635700_Order;

public interface K2635700_OrderState {

    void nextState(K2635700_Order order);

    void cancelOrder(K2635700_Order order);

    String getStatus();
}