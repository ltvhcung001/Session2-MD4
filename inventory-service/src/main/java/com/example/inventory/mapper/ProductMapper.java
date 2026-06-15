package com.example.inventory.mapper;

import com.example.inventory.dto.ProductResponseDTO;
import com.example.inventory.entity.ProductEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    ProductResponseDTO toResponseDTO(ProductEntity entity);
}
