package com.charan.aiecommerceplatform.repository;

import com.charan.aiecommerceplatform.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}