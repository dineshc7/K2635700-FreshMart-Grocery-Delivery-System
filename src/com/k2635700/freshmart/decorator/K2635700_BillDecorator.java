package com.k2635700.freshmart.decorator;

public abstract class K2635700_BillDecorator
        implements K2635700_BillComponent {

    protected K2635700_BillComponent component;

    public K2635700_BillDecorator(
            K2635700_BillComponent component) {

        this.component = component;
    }
}