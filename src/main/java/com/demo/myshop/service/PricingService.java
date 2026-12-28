package com.demo.myshop.service;

import com.demo.myshop.model.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class PricingService {

    private static final Logger log = LoggerFactory.getLogger(PricingService.class);

    public int calculateTotal(Order order) {
        log.info("Calculating total: order={} hasCoupon={}",
                order.id(), order.coupon() != null);

        int percentOff = order.coupon().percentOff();
        int amount = order.amount();
        return amount - amount * percentOff / 100;
    }
}