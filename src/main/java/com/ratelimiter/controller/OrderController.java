package com.ratelimiter.controller; 

import com.apigateway.entity.Order;
import com.ratelimiter.dto.request.OrderRequest; 
import com.ratelimiter.dto.response.ApiResponse; 
import com.ratelimiter.service.OrderService; 

import jakarta.validation.Valid; 
import lombok.RequiredArgsConstructor; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.ResponseEntity; 
import org.springframework.web.bind.annotation.*; 

import java.util.List; 

@RestController 
@RequestMapping("/api/orders") 
@RequiredArgsConstructor 
public class OrderController { 

    private final OrderService orderService; 

    @PostMapping 
    public ResponseEntity<ApiResponse<Order>> createOrder(@Valid @RequestBody OrderRequest request) { 
        Order order = orderService.createOrder(request); 
        return ResponseEntity.status(HttpStatus.CREATED) 
                .body(new ApiResponse<>(true, "Order created successfully", order)); 
    } 

    @GetMapping 
    public ResponseEntity<ApiResponse<List<jakarta.persistence.criteria.Order>>> getAllOrders() { 
        List<jakarta.persistence.criteria.Order> orders = orderService.getAllOrders();
        return ResponseEntity.ok(new ApiResponse<>(true, "Orders fetched successfully", orders)); 
    } 

    @GetMapping("/{id}") 
    public ResponseEntity<ApiResponse<jakarta.persistence.criteria.Order>> getOrderById(@PathVariable Long id) { 
        jakarta.persistence.criteria.Order order = orderService.getOrderById(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Order fetched successfully", order)); 
    } 

    @PutMapping("/{id}") 
    public ResponseEntity<ApiResponse<jakarta.persistence.criteria.Order>> updateOrder(@PathVariable Long id, @Valid @RequestBody OrderRequest request) { 
        jakarta.persistence.criteria.Order order = orderService.updateOrder(id, request); 
        return ResponseEntity.ok(new ApiResponse<>(true, "Order updated successfully", order)); 
    } 

    @DeleteMapping("/{id}") 
    public ResponseEntity<ApiResponse<String>> deleteOrder(@PathVariable Long id) { 
        orderService.deleteOrder(id); 
        return ResponseEntity.ok(new ApiResponse<>(true, "Order deleted successfully", null)); 
    } 
}
