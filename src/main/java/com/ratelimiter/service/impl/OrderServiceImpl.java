package com.ratelimiter.service.impl;

import com.apigateway.entity.Order;
import com.ratelimiter.dto.request.OrderRequest;
import com.ratelimiter.exception.ResourceNotFoundException;
import com.ratelimiter.service.OrderService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    // FIXED: Changed to ConcurrentHashMap to ensure thread safety for a shared in-memory DB
    private final Map<Long, Order> db = new ConcurrentHashMap<>();
    private final AtomicLong idGen = new AtomicLong(1);

    @Override
    public Order createOrder(OrderRequest request) {

        Order order = new Order();

        order.setId(idGen.getAndIncrement());
        order.setProductName(request.getProductId());
        order.setQuantity(request.getQuantity());
        order.setStatus("CREATED");

        db.put(order.getId(), order);

        return order;
    }

    @Override
    public List getAllOrders() {
        return new ArrayList<>(db.values());
    }

    @Override
    public jakarta.persistence.criteria.Order getOrderById(Long id) {
        return (jakarta.persistence.criteria.Order) Optional.ofNullable(db.get(id))
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
    }

    @Override
    public jakarta.persistence.criteria.Order updateOrder(Long id, OrderRequest request) {
        Order order = (Order) getOrderById(id);

        order.setProductName(request.getProductId());
        order.setQuantity(request.getQuantity());

        db.put(id, order);
        return (jakarta.persistence.criteria.Order) order;
    }

    @Override
    public void deleteOrder(Long id) {
        // FIXED: Ensure the order exists before silently trying to remove it
        if (!db.containsKey(id)) {
            throw new ResourceNotFoundException("Order not found with id: " + id);
        }
        db.remove(id);
    }
}
