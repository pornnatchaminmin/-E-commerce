package StrategyPattern;

import Datamodels.Order;

public class OrderCalculator {

    public double calculateFinalPrice(Order order, DiscountStrategy fixedDiscount){
        return fixedDiscount.applyDiscount(order);
    }
}