package com.example.demo.orderService.service.impl;

import com.example.demo.orderService.service.OrderService;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl implements OrderService {
    @Override
    public String getHeathStatus(){
        return "OrderService is Up";
    }
}
