package com.example.inventory.controller;

import com.example.inventory.model.Order;
import com.example.inventory.service.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public Order placeOrder(@RequestParam Long productId,
                            @RequestParam int quantity) {
        return service.placeOrder(productId, quantity);
    }
}
