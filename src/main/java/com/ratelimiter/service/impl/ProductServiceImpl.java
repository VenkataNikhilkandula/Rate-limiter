package com.ratelimiter.service.impl;

import com.apigateway.entity.Product;
import com.ratelimiter.dto.request.ProductRequest;
import com.ratelimiter.exception.ResourceNotFoundException;
import com.ratelimiter.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    // In-memory DB (for demo only)
    private final Map<Long, Product> db = new HashMap<>();
    private final AtomicLong idGen = new AtomicLong(1);

    @Override
    public Product createProduct(ProductRequest request) {

        Product product = new Product();

        product.setId(idGen.getAndIncrement());
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());

        db.put(product.getId(), product);

        return product;
    }


    @Override
    public List getAllProducts() {
        return new ArrayList<>(db.values());
    }

    @Override
    public Product getProductById(Long id) {
        return Optional.ofNullable(db.get(id))
                .orElseThrow(() ->
                        new ResourceNotFoundException("Product not found with id: " + id));
    }

    @Override
    public Product updateProduct(Long id, ProductRequest request) {

        Product product = getProductById(id);

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());

        db.put(id, product);
        return product;
    }

    @Override
    public void deleteProduct(Long id) {
        db.remove(id);
    }
}