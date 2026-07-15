package com.tea.controller;

import com.tea.dto.CreateOrderDTO;
import com.tea.entity.Order;
import com.tea.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class OrderController {

    private final OrderService orderService;

    // 创建订单（点单）
    @PostMapping("/create")
    public String createOrder(@RequestBody CreateOrderDTO orderDTO) {
        return orderService.createOrder(orderDTO);
    }

    // 查询所有订单
    @GetMapping("/list")
    public List<Order> getOrders() {
        return orderService.getAllOrders();
    }

    // 查询未完成订单（后厨用）
    @GetMapping("/pending")
    public List<Order> getPendingOrders() {
        return orderService.getPendingOrders();
    }

    // 更新订单状态（后厨用）
    @PutMapping("/status/{orderId}")
    public String updateOrderStatus(@PathVariable Integer orderId, @RequestParam Integer status) {
        return orderService.updateOrderStatus(orderId, status);
    }
}