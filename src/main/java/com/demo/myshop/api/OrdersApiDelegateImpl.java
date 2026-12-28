package com.demo.myshop.api;

import com.demo.myshop.api.model.OrderTotal;
import com.demo.myshop.model.Order;
import com.demo.myshop.repository.OrderRepository;
import com.demo.myshop.service.PricingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrdersApiDelegateImpl implements OrdersApiDelegate {


    private final OrderRepository orderRepository;
    private final PricingService pricingService;

    @Override
    public ResponseEntity<OrderTotal> getOrderTotal(Integer id) {
        Order order = orderRepository.findById(id).orElse(null);
        if (order == null) {
            return ResponseEntity.notFound().build();
        }
        int total = pricingService.calculateTotal(order);
        return ResponseEntity.ok(new OrderTotal(id, total));
    }

}
