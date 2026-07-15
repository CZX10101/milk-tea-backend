package com.tea.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tea.dto.CreateOrderDTO;
import com.tea.entity.Order;
import com.tea.mapper.OrderMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final JdbcTemplate jdbcTemplate;
    private final OrderMapper orderMapper;
    private final ObjectMapper objectMapper;

    @Transactional
    public String createOrder(CreateOrderDTO dto) {
        // 1. 生成订单号
        String orderNo = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"))
                + String.format("%04d", (int)(Math.random() * 10000));

        // 2. 计算总金额
        BigDecimal totalAmount = BigDecimal.ZERO;
        for (CreateOrderDTO.OrderItemDTO item : dto.getItems()) {
            BigDecimal itemTotal = item.getUnitPrice().multiply(new BigDecimal(item.getQuantity()));
            if (item.getToppings() != null) {
                for (CreateOrderDTO.ToppingDTO topping : item.getToppings()) {
                    itemTotal = itemTotal.add(topping.getPrice().multiply(new BigDecimal(item.getQuantity())));
                }
            }
            totalAmount = totalAmount.add(itemTotal);
        }

        BigDecimal discount = dto.getDiscountAmount() != null ? dto.getDiscountAmount() : BigDecimal.ZERO;
        BigDecimal actualAmount = totalAmount.subtract(discount);

        // 3. 插入订单主表
        String orderSql = "INSERT INTO orders (order_no, total_amount, discount_amount, actual_amount, " +
                "payment_method, status, customer_name, customer_phone, remark, created_at, updated_at) " +
                "VALUES (?, ?, ?, ?, ?, 0, ?, ?, ?, NOW(), NOW())";

        jdbcTemplate.update(orderSql,
                orderNo,
                totalAmount,
                discount,
                actualAmount,
                dto.getPaymentMethod() != null ? dto.getPaymentMethod() : "微信",
                dto.getCustomerName(),
                dto.getCustomerPhone(),
                dto.getRemark()
        );

        // 4. 获取订单ID
        Integer orderId = jdbcTemplate.queryForObject("SELECT LAST_INSERT_ID()", Integer.class);

        // 5. 插入订单明细
        for (CreateOrderDTO.OrderItemDTO item : dto.getItems()) {
            BigDecimal subtotal = item.getUnitPrice().multiply(new BigDecimal(item.getQuantity()));
            if (item.getToppings() != null) {
                for (CreateOrderDTO.ToppingDTO topping : item.getToppings()) {
                    subtotal = subtotal.add(topping.getPrice().multiply(new BigDecimal(item.getQuantity())));
                }
            }

            String toppingsJson = "[]";
            if (item.getToppings() != null && !item.getToppings().isEmpty()) {
                try {
                    toppingsJson = objectMapper.writeValueAsString(item.getToppings());
                } catch (Exception e) {
                    toppingsJson = "[]";
                }
            }

            String itemSql = "INSERT INTO order_item (order_id, product_id, product_name, spec, " +
                    "sugar_level, unit_price, quantity, subtotal, toppings, created_at) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, NOW())";

            jdbcTemplate.update(itemSql,
                    orderId,
                    item.getProductId(),
                    item.getProductName(),
                    item.getSpec() != null ? item.getSpec() : "冷",
                    item.getSugarLevel() != null ? item.getSugarLevel() : "正常",
                    item.getUnitPrice(),
                    item.getQuantity(),
                    subtotal,
                    toppingsJson
            );
        }

        return "订单创建成功，订单号：" + orderNo;
    }

    public List<Order> getAllOrders() {
        String sql = "SELECT * FROM orders ORDER BY created_at DESC";
        return jdbcTemplate.query(sql, orderMapper);
    }

    public List<Order> getPendingOrders() {
        String sql = "SELECT * FROM orders WHERE status IN (0, 1) ORDER BY created_at ASC";
        return jdbcTemplate.query(sql, orderMapper);
    }

    public String updateOrderStatus(Integer orderId, Integer status) {
        String sql = "UPDATE orders SET status = ? WHERE id = ?";
        int rows = jdbcTemplate.update(sql, status, orderId);
        if (rows > 0) {
            String statusText;
            switch (status) {
                case 0 -> statusText = "待制作";
                case 1 -> statusText = "制作中";
                case 2 -> statusText = "已完成";
                case 3 -> statusText = "已取消";
                default -> statusText = "未知";
            }
            return "订单状态已更新为：" + statusText;
        }
        return "订单不存在";
    }
}