package com.example.transactions_properties.service;

import com.example.transactions_properties.entity.Order;
import com.example.transactions_properties.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {
    private OrderRepository orderRepository;
    private PaymentAuditService paymentAuditService;
    public OrderService(OrderRepository orderRepository,PaymentAuditService paymentAuditService){
        this.orderRepository=orderRepository;
        this.paymentAuditService=paymentAuditService;
    }
    @Transactional
    public void placeOrder(Order order){
        orderRepository.save(order);
        try{
            paymentAuditService.audit(order);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
