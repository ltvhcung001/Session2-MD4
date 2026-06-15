package com.example.demo.orderService.service;

import com.example.demo.orderService.dto.response.ProductResponseDTO;

public interface ProductService {
    ProductResponseDTO getProductById(Long id);
}
