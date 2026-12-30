package com.k2635700.freshmart.services;

import com.k2635700.freshmart.decorator.*;
import com.k2635700.freshmart.models.*;
import com.k2635700.freshmart.strategy.*;

public class K2635700_InvoiceService {

    public void generateInvoice(
            K2635700_Order order) {

        double productTotal = 0;

        for (K2635700_OrderItem item
                : order.getItems()) {

            productTotal +=
                    item.calculateSubtotal();
        }

        K2635700_Product product =
                order.getItems()
                        .get(0)
                        .getProduct();

        K2635700_PricingStrategy strategy =
                K2635700_StrategyFactory
                        .getStrategy(
                                product.getCategory());

        double discountRate = 0;

        if (productTotal > 10000) {

            discountRate =
                    strategy.getDiscountRate();
        }

        K2635700_BillComponent bill =
                new K2635700_TaxDecorator(

                        new K2635700_DeliveryFeeDecorator(

                                new K2635700_DiscountDecorator(

                                        new K2635700_BaseBill(
                                                productTotal),

                                        discountRate),

                                strategy.getDeliveryFee()),

                        strategy.getTaxRate());

        System.out.println(
                "\n========================");

        System.out.println(
                "FRESHMART INVOICE");

        System.out.println(
                "========================");

        System.out.println(
                "Customer: "
                + order.getCustomer()
                        .getFullName());

        System.out.println(
                "Order ID: "
                + order.getOrderId());

        System.out.println(
                "Product Total: Rs "
                + productTotal);

        System.out.println(
                "Discount: "
                + (discountRate * 100)
                + "%");

        System.out.println(
                "Delivery Fee: Rs "
                + strategy.getDeliveryFee());

        System.out.println(
                "Tax: "
                + (strategy.getTaxRate() * 100)
                + "%");

        System.out.println(
                "Final Amount: Rs "
                + bill.calculate());

        System.out.println(
                "========================");
    }
}