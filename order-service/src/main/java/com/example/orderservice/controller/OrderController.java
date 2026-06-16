package com.example.orderservice.controller;

import com.example.orderservice.dto.BaseResponse;
import com.example.orderservice.dto.OrderDTO;
import com.example.orderservice.dto.OrderRequestDTO;
import com.example.orderservice.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<BaseResponse<OrderDTO>> createOrder(@Valid @RequestBody OrderRequestDTO request) {
        // Gọi Service thực thi logic nghiệp vụ, Controller chỉ nhận Request, Validate và trả về Response
        OrderDTO createdOrder = orderService.createOrder(request);
        
        BaseResponse<OrderDTO> response = BaseResponse.<OrderDTO>builder()
                .message("Order created successfully")
                .data(createdOrder)
                .build();
                
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
