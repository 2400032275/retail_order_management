package com.example.retail.controller;

import com.example.retail.dto.OrderRequestDto;
import com.example.retail.model.Order;
import com.example.retail.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Order> createOrder(
            @RequestBody OrderRequestDto request) {

        return ResponseEntity.status(201)
                .body(service.createOrder(request));
    }
}
