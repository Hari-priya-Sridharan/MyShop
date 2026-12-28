package com.demo.myshop.repository;

import com.demo.myshop.model.Coupon;
import com.demo.myshop.model.Order;
import java.util.Map;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class OrderRepository {

    private final Map<Integer, Order> orders = Map.of(
            1, new Order(1, 1000, new Coupon("SAVE10", 10)),
            2, new Order(2, 1000, null)
    );

    public Optional<Order> findById(int id) {
        return Optional.ofNullable(orders.get(id));
    }
}