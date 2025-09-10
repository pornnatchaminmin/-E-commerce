package StrategyPattern;

import Datamodels.Order;
/* 
 * interface สำหรับกลยุทธ์ส่วนลด
 */
public interface DiscountStrategy {
    double applyDiscount(Order order);
}