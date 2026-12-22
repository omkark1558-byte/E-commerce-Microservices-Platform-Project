package com.ecommerce.ecommerce_order_service.client;

import com.ecommerce.ecommerce_order_service.dto.ProductDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "product-service")
public interface ProductClient {

    // 1. Get Product by ID method
    @GetMapping("/api/products/{id}")
    ProductDto getProductById(@PathVariable("id") Long id);

    // 2. Reduce Stock method
    @PutMapping("/api/products/reduce-stock")
    void reduceStock(@RequestParam("productId") Long productId, @RequestParam("quantity") Integer quantity);
}