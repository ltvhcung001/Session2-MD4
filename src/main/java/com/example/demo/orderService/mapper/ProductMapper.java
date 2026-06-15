package com.example.demo.orderService.mapper;

import com.example.demo.orderService.dto.response.ProductResponseDTO;
import com.example.demo.orderService.entity.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    ProductResponseDTO toResponseDTO(Product product);
}
