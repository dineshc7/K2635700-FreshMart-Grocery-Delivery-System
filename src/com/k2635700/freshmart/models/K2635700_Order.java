package com.k2635700.freshmart.models;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import com.k2635700.freshmart.state.K2635700_OrderState;
import com.k2635700.freshmart.state.K2635700_PlacedState;
import com.k2635700.freshmart.observer.K2635700_OrderSubject;

public class K2635700_Order {

    private String orderId;
    private K2635700_Customer customer;
    private List<K2635700_OrderItem> items;
    private K2635700_OrderState state;
    private K2635700_OrderSubject subject;

    private LocalDate deliveryDate;
    private String timeSlot;

    public K2635700_Order() {

        items = new ArrayList<>();
        state = new K2635700_PlacedState();
        subject = new K2635700_OrderSubject();
        orderId = "ORD" + System.currentTimeMillis();

    }

    public void addItem(
            K2635700_OrderItem item) {

        items.add(item);
    }

    public List<K2635700_OrderItem> getItems() {
        return items;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public K2635700_Customer getCustomer() {
        return customer;
    }

    public void setCustomer(
            K2635700_Customer customer) {

        this.customer = customer;
    }

    public LocalDate getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(
            LocalDate deliveryDate) {

        this.deliveryDate = deliveryDate;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    public void setTimeSlot(
            String timeSlot) {

        this.timeSlot = timeSlot;
    }

    public void setState(
        K2635700_OrderState state) {

    this.state = state;
    }

    public K2635700_OrderState getState() {
        return state;
    }

    public void nextState() {
        state.nextState(this);
    }

    public void cancelOrder() {
        state.cancelOrder(this);
    }

    public K2635700_OrderSubject getSubject() {
        return subject;
    }
}