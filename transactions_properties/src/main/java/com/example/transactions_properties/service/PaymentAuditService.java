package com.example.transactions_properties.service;

import com.example.transactions_properties.entity.Order;
import com.example.transactions_properties.entity.PaymentAudit;
import com.example.transactions_properties.repository.OrderRepository;
import com.example.transactions_properties.repository.PaymentAuditRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PaymentAuditService {
    private PaymentAuditRepository paymentAuditRepository;
    public PaymentAuditService(PaymentAuditRepository paymentAuditRepository){
        this.paymentAuditRepository=paymentAuditRepository;
    }
    @Transactional(propagation = Propagation.NEVER)
    public void audit(Order order){
        PaymentAudit paymentAudit = new PaymentAudit(order.getAmount(),order.getId(),true);
        paymentAuditRepository.save(paymentAudit);
    }
}
