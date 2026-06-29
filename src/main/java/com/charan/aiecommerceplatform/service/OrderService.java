package com.charan.aiecommerceplatform.service;

import com.charan.aiecommerceplatform.entity.Order;
import com.charan.aiecommerceplatform.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    // Place Order
    public Order placeOrder(Order order) {
        return orderRepository.save(order);
    }

    // Get All Orders
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // Get Order By Id
    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    // Cancel Order
    public void cancelOrder(Long id) {
        orderRepository.deleteById(id);
    }
}