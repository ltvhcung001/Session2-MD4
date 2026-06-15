package com.example.inventory.service;

import com.example.inventory.dto.ProductResponseDTO;
import com.example.inventory.entity.ProductEntity;
import com.example.inventory.mapper.ProductMapper;
import com.example.inventory.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public List<ProductResponseDTO> getAllProducts() {
        return productRepository.findAll().stream()
                .map(productMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    public ProductResponseDTO getProductById(Long id) {
        ProductEntity entity = productRepository.findById(id)
                .orElseThrow(() -> new com.example.inventory.exception.ResourceNotFoundException("Product not found with id: " + id));
        return productMapper.toResponseDTO(entity);
    }
}
