package com.ratelimiter.service;

import com.apigateway.entity.Product;
import com.ratelimiter.dto.request.ProductRequest;


import java.util.List;

public interface ProductService {

    Product createProduct(ProductRequest request);

    List<ProductRequest> getAllProducts();

    Product getProductById(Long id);

    Product updateProduct(Long id, ProductRequest request);

    void deleteProduct(Long id);
}