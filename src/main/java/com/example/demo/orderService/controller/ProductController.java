package com.example.demo.orderService.controller;

import com.example.demo.orderService.dto.response.ApiResponse;
import com.example.demo.orderService.dto.response.ProductResponseDTO;
import com.example.demo.orderService.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductResponseDTO>> getProduct(@PathVariable Long id){
        return ResponseEntity.ok(
                ApiResponse.<ProductResponseDTO>builder()
                        .code(200)
                        .message("Success")
                        .result(productService.getProductById(id))
                        .build()
        );
    }
}
