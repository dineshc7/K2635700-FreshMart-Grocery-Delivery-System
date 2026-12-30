package com.k2635700.freshmart.observer;

public class K2635700_CustomerObserver
        implements K2635700_OrderObserver {

    private String customerName;

    public K2635700_CustomerObserver(
            String customerName) {

        this.customerName = customerName;
    }

    @Override
    public void update(String message) {

        System.out.println(
                "Notification for "
                + customerName
                + ": "
                + message);
    }
}