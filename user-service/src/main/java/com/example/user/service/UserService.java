package com.example.user.service;

import com.example.user.dto.PageResponse;
import com.example.user.dto.UserResponseDTO;
import com.example.user.entity.UserEntity;
import com.example.user.mapper.UserMapper;
import com.example.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public com.example.user.dto.PageResponse<UserResponseDTO> getAllUsers(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<UserEntity> pageResult = userRepository.findAll(pageable);
        
        List<UserResponseDTO> data = pageResult.getContent().stream()
                .map(userMapper::toResponseDTO)
                .collect(Collectors.toList());
                
        return PageResponse.of(data, pageResult.getTotalElements(), page, size);
    }

    public UserResponseDTO getUserById(Long id) {
        UserEntity entity = userRepository.findById(id)
                .orElseThrow(() -> new com.example.user.exception.ResourceNotFoundException("User not found with id: " + id));
        return userMapper.toResponseDTO(entity);
    }
}
