package com.k2635700.freshmart.services;

import java.util.ArrayList;
import java.util.List;

import com.k2635700.freshmart.models.K2635700_Order;

public class K2635700_OrderManager {

    private List<K2635700_Order> orders;

    public K2635700_OrderManager() {

        orders = new ArrayList<>();
    }

    public void addOrder(
            K2635700_Order order) {

        orders.add(order);
    }

    public List<K2635700_Order> getOrders() {

        return orders;
    }

    public void displayOrders() {

        if (orders.isEmpty()) {

            System.out.println(
                    "No Orders Found");

            return;
        }

        for (K2635700_Order order
                : orders) {

            System.out.println(
                    "Order ID: "
                    + order.getOrderId()
                    + " | State: "
                    + order.getState()
                            .getStatus());
        }
    }

    public K2635700_Order findOrder(
            String orderId) {

        for (K2635700_Order order : orders) {

            if (order.getOrderId()
                    .equals(orderId)) {

                return order;
            }
        }

        return null;
    }
}