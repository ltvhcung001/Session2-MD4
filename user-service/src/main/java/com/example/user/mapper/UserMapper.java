package com.example.user.mapper;

import com.example.user.dto.UserResponseDTO;
import com.example.user.entity.UserEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserResponseDTO toResponseDTO(UserEntity entity);
}
