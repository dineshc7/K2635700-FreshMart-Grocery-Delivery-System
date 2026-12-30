package com.k2635700.freshmart.services;

import java.util.HashMap;
import java.util.Map;

import com.k2635700.freshmart.models.K2635700_Customer;

public class K2635700_CustomerManager {

    private Map<String,
            K2635700_Customer> customers;

    public K2635700_CustomerManager() {

        customers = new HashMap<>();
    }

    public void registerCustomer(
            K2635700_Customer customer) {

        customers.put(
                customer.getNic(),
                customer);
    }

    public K2635700_Customer getCustomer(
            String nic) {

        return customers.get(nic);
    }
}