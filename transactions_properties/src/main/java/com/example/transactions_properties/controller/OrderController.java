package com.example.transactions_properties.controller;

import com.example.transactions_properties.entity.Order;
import com.example.transactions_properties.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private OrderService orderService;
    public OrderController(OrderService orderService){
        this.orderService=orderService;
    }

    @PostMapping
    public ResponseEntity<String> CreateOrder(@RequestBody Order order){
        orderService.placeOrder(order);

        return ResponseEntity.ok("order done");
    }
}
