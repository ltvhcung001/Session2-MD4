package com.example.demo.orderService.service.impl;

import com.example.demo.orderService.dto.response.ProductResponseDTO;
import com.example.demo.orderService.entity.Product;
import com.example.demo.orderService.mapper.ProductMapper;
import com.example.demo.orderService.repository.ProductRepository;
import com.example.demo.orderService.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductResponseDTO getProductById(Long id){
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("product not found"));
        return productMapper.toResponseDTO(product);
    }
}
