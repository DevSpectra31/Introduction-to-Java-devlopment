package com.example.transactions_properties.repository;

import com.example.transactions_properties.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
