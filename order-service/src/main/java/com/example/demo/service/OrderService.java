package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.Order;

public interface OrderService {
    Order saveOrder(Order order);
    List<Order> getAllOrders();
    Order getOrderById(Long id);
    void deleteOrder(Long id);
}
