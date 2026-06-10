package com.ratelimiter.service;

import com.ratelimiter.dto.request.OrderRequest;

import jakarta.persistence.criteria.Order;

import java.util.List;

public interface OrderService {

    com.apigateway.entity.Order createOrder(OrderRequest request);

    List<Order> getAllOrders();

    Order getOrderById(Long id);

    Order updateOrder(Long id, OrderRequest request);

    void deleteOrder(Long id);
}