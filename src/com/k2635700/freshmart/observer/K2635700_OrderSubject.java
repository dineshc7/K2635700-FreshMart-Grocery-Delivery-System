package com.k2635700.freshmart.observer;

import java.util.ArrayList;
import java.util.List;

public class K2635700_OrderSubject {

    private List<K2635700_OrderObserver>
            observers =
            new ArrayList<>();

    public void attach(
            K2635700_OrderObserver observer) {

        observers.add(observer);
    }

    public void detach(
            K2635700_OrderObserver observer) {

        observers.remove(observer);
    }

    public void notifyObservers(
            String message) {

        for (K2635700_OrderObserver obs
                : observers) {

            obs.update(message);
        }
    }
}