package org.example.bai3.controller;

import lombok.RequiredArgsConstructor;
import org.example.bai3.repository.impl.IOrderRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/order")
public class OrderController {

    private final IOrderRepository orderRepository;

    @PostMapping("/buy")
    public String buy(@RequestParam Long productId,
                      @RequestParam int quantity) {

        return orderRepository.buyProduct(productId, quantity);
    }
}
