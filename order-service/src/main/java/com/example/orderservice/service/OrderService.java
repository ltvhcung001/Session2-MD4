package com.example.orderservice.service;

import com.example.orderservice.dto.OrderDTO;
import com.example.orderservice.dto.OrderRequestDTO;
import com.example.orderservice.entity.Course;
import com.example.orderservice.entity.Order;
import com.example.orderservice.entity.Student;
import com.example.orderservice.exception.ResourceNotFoundException;
import com.example.orderservice.repository.CourseRepository;
import com.example.orderservice.repository.OrderRepository;
import com.example.orderservice.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;

    @Transactional
    public OrderDTO createOrder(OrderRequestDTO request) {
        // 1. Kiểm tra sinh viên có tồn tại không
        Student student = studentRepository.findById(request.getStudentId())
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + request.getStudentId()));

        // 2. Kiểm tra khóa học có tồn tại không
        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + request.getCourseId()));

        // 3. Logic nghiệp vụ tính toán (ở đây là lấy giá khóa học làm tổng tiền)
        Order order = new Order();
        order.setStudent(student);
        order.setCourse(course);
        order.setTotalAmount(course.getPrice());
        order.setOrderDate(LocalDateTime.now());
        order.setStatus("CREATED");

        // 4. Lưu xuống database
        Order savedOrder = orderRepository.save(order);

        // 5. Chuyển Entity sang DTO và trả về
        return OrderDTO.builder()
                .id(savedOrder.getId())
                .studentId(savedOrder.getStudent().getId())
                .courseId(savedOrder.getCourse().getId())
                .totalAmount(savedOrder.getTotalAmount())
                .orderDate(savedOrder.getOrderDate())
                .status(savedOrder.getStatus())
                .build();
    }
}
